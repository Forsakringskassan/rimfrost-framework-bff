package se.fk.rimfrost.framework.bff.informationsaccess;

/**
 * Kastas när ett informationsaccess-event inte kan publiceras. Datat ska då inte visas
 * (FBFF-FR-07.3), så felet får gå vidare till {@code GlobalExceptionMapper} som svarar 500.
 */
public class InformationsaccessPublishException extends RuntimeException
{
   public InformationsaccessPublishException(String message)
   {
      super(message);
   }

   public InformationsaccessPublishException(String message, Throwable cause)
   {
      super(message, cause);
   }
}
