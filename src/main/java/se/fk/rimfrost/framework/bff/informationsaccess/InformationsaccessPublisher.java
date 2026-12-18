package se.fk.rimfrost.framework.bff.informationsaccess;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import se.fk.rimfrost.framework.bff.ilogg.ILogg;
import se.fk.rimfrost.framework.bff.ilogg.exception.ILoggException;
import se.fk.rimfrost.informationsaccess.Idtyp;
import se.fk.rimfrost.informationsaccess.InformationsaccessEvent;

import java.time.OffsetDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Publicerar ett informationsaccess-event till ILoggen för det data en BFF skickar till
 * frontend (FBFF-FR-07).
 *
 * <p>Anropa {@link #publish} efter att svaret har mappats men innan det returneras, så att ingen
 * åtkomst loggas för data som aldrig visas och inget data visas utan loggad åtkomst.
 *
 * <p>Eventets källa är {@code rimfrost.bff.informationsaccess.kalla} om den är satt, annars
 * {@code quarkus.application.name} (som default är BFF:ens artifactId).
 */
@ApplicationScoped
public class InformationsaccessPublisher
{
   private static final TypeReference<Map<String, Object>> MAP_TYPE = new TypeReference<>()
   {
   };

   @Inject
   ILogg iLogg;

   @Inject
   ObjectMapper objectMapper;

   @ConfigProperty(name = "rimfrost.bff.informationsaccess.kalla")
   Optional<String> kalla;

   @ConfigProperty(name = "quarkus.application.name")
   String applicationName;

   /**
    * Publicerar ett informationsaccess-event för ett GET-svar från regeltjänsten.
    *
    * @param handlaggningId handläggningen som datat hör till
    * @param response regeltjänstens svar, med både data och informationsaccess-data
    * @throws InformationsaccessPublishException om svaret saknar informationsaccess-data eller
    *       om eventet inte kan publiceras (FBFF-FR-07.3)
    */
   public void publish(UUID handlaggningId, InformationsaccessResponse<?> response)
   {
      var informationsaccess = response.informationsaccess();
      if (informationsaccess == null)
      {
         throw new InformationsaccessPublishException(
               "Backend response for handlaggning " + handlaggningId + " has no informationsaccess data");
      }

      var event = new InformationsaccessEvent();
      event.setId(UUID.randomUUID().toString());
      event.setAnvandare(toIdtyp(informationsaccess.anvandare()));
      event.setTidpunkt(OffsetDateTime.now());
      event.setKalla(kalla());
      event.setHandlaggningId(handlaggningId.toString());
      event.setUppgiftId(informationsaccess.uppgiftId().toString());
      event.setRegelId(informationsaccess.regelId().toString());
      event.setRegelVersion(informationsaccess.regelVersion());
      event.setVisadInformation(objectMapper.convertValue(response.data(), MAP_TYPE));

      try
      {
         iLogg.publish(event);
      }
      catch (ILoggException e)
      {
         throw new InformationsaccessPublishException(
               "Failed to publish informationsaccess event for uppgift " + informationsaccess.uppgiftId(), e);
      }
   }

   String kalla()
   {
      return kalla.orElse(applicationName);
   }

   private static Idtyp toIdtyp(Anvandare anvandare)
   {
      var idtyp = new Idtyp();
      idtyp.setTypId(anvandare.typId());
      idtyp.setVarde(anvandare.varde());
      return idtyp;
   }
}
