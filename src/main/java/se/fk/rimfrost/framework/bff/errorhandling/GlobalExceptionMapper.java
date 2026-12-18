package se.fk.rimfrost.framework.bff.errorhandling;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

@ApplicationScoped
public class GlobalExceptionMapper
{
   private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionMapper.class);

   static final String LOGGING_RESPONSE_FILTER = "se.fk.github.logging.callerinfo.filter.LoggingContextClientResponseFilter";

   @ServerExceptionMapper
   public Response handleWebApplicationException(WebApplicationException e)
   {
      LOGGER.error("Upstream error status={}", e.getResponse().getStatus(), e);
      return Response.status(e.getResponse().getStatus())
            .entity(new ErrorResponse("Upstream error")).build();
   }

   // MicroProfile REST Client spec: transport-level errors throw ProcessingException
   @ServerExceptionMapper
   public Response handleProcessingException(ProcessingException e)
   {
      LOGGER.error("Backend unreachable", e);
      return Response.status(502).entity(new ErrorResponse("Upstream unavailable")).build();
   }

   // Catch-all: handles exceptions not matched above. In particular, LoggingContextClientResponseFilter
   // from fk-logging NPEs when there are no response headers (connection-reset scenario), which bypasses
   // the ProcessingException path. Walking suppressed exceptions finds the underlying IOException.
   // Sometimes that NPE carries no IOException at all; then the frame it was thrown from is the only
   // sign that it was a transport failure (FBFF-FR-01.6).
   @ServerExceptionMapper
   public Response handleException(Exception e)
   {
      if (isNetworkError(e) || isLoggingFilterNpe(e))
      {
         LOGGER.error("Backend unreachable", e);
         return Response.status(502).entity(new ErrorResponse("Upstream unavailable")).build();
      }
      LOGGER.error("Internal error", e);
      return Response.status(500).entity(new ErrorResponse("Internal server error")).build();
   }

   // Walks the full exception graph (cause chain + suppressed) looking for IOException.
   // Suppressed traversal is needed because RESTEasy Reactive may suppress the original
   // network IOException under the NPE thrown by the logging filter.
   private static boolean isNetworkError(Throwable root)
   {
      Set<Throwable> visited = new HashSet<>();
      Deque<Throwable> queue = new ArrayDeque<>();
      if (root != null)
         queue.add(root);
      while (!queue.isEmpty())
      {
         Throwable t = queue.poll();
         if (!visited.add(t))
            continue;
         if (t instanceof IOException)
            return true;
         if (t.getCause() != null)
            queue.add(t.getCause());
         for (Throwable s : t.getSuppressed())
            queue.add(s);
      }
      return false;
   }

   // On a reset connection the response has no headers, and fk-logging's response filter
   // dereferences them unguarded. Remove this check once fk-logging guards the null.
   private static boolean isLoggingFilterNpe(Throwable e)
   {
      if (!(e instanceof NullPointerException))
         return false;
      for (StackTraceElement frame : e.getStackTrace())
      {
         if (LOGGING_RESPONSE_FILTER.equals(frame.getClassName()))
            return true;
      }
      return false;
   }
}
