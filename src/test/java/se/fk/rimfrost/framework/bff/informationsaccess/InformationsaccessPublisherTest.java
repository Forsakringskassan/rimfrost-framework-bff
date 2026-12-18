package se.fk.rimfrost.framework.bff.informationsaccess;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import se.fk.rimfrost.framework.bff.ilogg.ILogg;
import se.fk.rimfrost.framework.bff.ilogg.exception.ILoggException;
import se.fk.rimfrost.informationsaccess.InformationsaccessEvent;

import java.time.OffsetDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Enhetstester för hur {@link InformationsaccessPublisher} bygger och publicerar eventet, med ILogg mockad.
 */
class InformationsaccessPublisherTest
{
   private static final UUID HANDLAGGNING_ID = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
   private static final UUID UPPGIFT_ID = UUID.fromString("8a2b3c4d-5e6f-4a1b-8c2d-3e4f5a6b7c8d");
   private static final UUID REGEL_ID = UUID.fromString("a11f3429-3a6b-4389-ba1c-c2747b0fb45b");
   private static final String ANVANDARE_TYP_ID = "9b1e4f2a-6c3d-4e8b-a7f5-2d0c1b9e8a36";
   private static final String APPLICATION_NAME = "rimfrost-regel-test-bff";

   record Kund(String fornamn, String efternamn)
   {
   }

   record Data(UUID handlaggningId, Kund kund)
   {
   }

   private ILogg iLogg;
   private InformationsaccessPublisher publisher;

   @BeforeEach
   void setUp()
   {
      iLogg = Mockito.mock(ILogg.class);
      publisher = new InformationsaccessPublisher();
      publisher.iLogg = iLogg;
      publisher.objectMapper = new ObjectMapper();
      publisher.kalla = Optional.empty();
      publisher.applicationName = APPLICATION_NAME;
   }

   @Test
   @DisplayName("FBFF-FR-07.1, FBFF-FR-07.2: Eventet byggs av informationsaccess-data och det som visas")
   @SuppressWarnings("unchecked")
   void publish_buildsEventFromInformationsaccessAndData() throws ILoggException
   {
      var fore = OffsetDateTime.now();
      publisher.publish(HANDLAGGNING_ID, response());
      var efter = OffsetDateTime.now();

      var event = publishedEvent();
      var kund = (Map<String, Object>) event.getVisadInformation().get("kund");
      assertAll(
            () -> assertDoesNotThrow(() -> UUID.fromString(event.getId())),
            () -> assertEquals(ANVANDARE_TYP_ID, event.getAnvandare().getTypId()),
            () -> assertEquals("H123456", event.getAnvandare().getVarde()),
            () -> assertFalse(event.getTidpunkt().isBefore(fore)),
            () -> assertFalse(event.getTidpunkt().isAfter(efter)),
            () -> assertEquals(APPLICATION_NAME, event.getKalla()),
            () -> assertEquals(HANDLAGGNING_ID.toString(), event.getHandlaggningId()),
            () -> assertEquals(UPPGIFT_ID.toString(), event.getUppgiftId()),
            () -> assertEquals(REGEL_ID.toString(), event.getRegelId()),
            () -> assertEquals("1", event.getRegelVersion()),
            () -> assertEquals("Anna", kund.get("fornamn")),
            () -> assertFalse(event.getVisadInformation().containsKey("informationsaccess")));
   }

   @Test
   @DisplayName("FBFF-FR-07.4: Konfigurerad källa går före applikationsnamnet")
   void publish_usesConfiguredKalla() throws ILoggException
   {
      publisher.kalla = Optional.of("annan-kalla");

      publisher.publish(HANDLAGGNING_ID, response());

      assertEquals("annan-kalla", publishedEvent().getKalla());
   }

   @Test
   @DisplayName("FBFF-FR-07.2: Varje publicering får ett eget id")
   void publish_givesEachEventItsOwnId() throws ILoggException
   {
      publisher.publish(HANDLAGGNING_ID, response());
      publisher.publish(HANDLAGGNING_ID, response());

      var captor = ArgumentCaptor.forClass(InformationsaccessEvent.class);
      Mockito.verify(iLogg, Mockito.times(2)).publish(captor.capture());
      assertNotEquals(captor.getAllValues().get(0).getId(), captor.getAllValues().get(1).getId());
   }

   @Test
   @DisplayName("FBFF-FR-07.3: Om ILogg inte kan publicera kastas ett fel")
   void publish_throws_whenILoggFails() throws ILoggException
   {
      var cause = new ILoggException("Kafka unavailable", new RuntimeException("nack"));
      Mockito.doThrow(cause).when(iLogg).publish(Mockito.any());

      var thrown = assertThrows(InformationsaccessPublishException.class,
            () -> publisher.publish(HANDLAGGNING_ID, response()));
      assertSame(cause, thrown.getCause());
   }

   @Test
   @DisplayName("FBFF-FR-07.3: Saknas informationsaccess-data kastas ett fel och inget publiceras")
   void publish_throws_whenInformationsaccessMissing()
   {
      var response = new InformationsaccessResponse<>(new Data(HANDLAGGNING_ID, null), null);

      assertThrows(InformationsaccessPublishException.class,
            () -> publisher.publish(HANDLAGGNING_ID, response));
      Mockito.verifyNoInteractions(iLogg);
   }

   private InformationsaccessEvent publishedEvent() throws ILoggException
   {
      var captor = ArgumentCaptor.forClass(InformationsaccessEvent.class);
      Mockito.verify(iLogg).publish(captor.capture());
      return captor.getValue();
   }

   private static InformationsaccessResponse<Data> response()
   {
      var informationsaccess = new Informationsaccess(UPPGIFT_ID, REGEL_ID, "1",
            new Anvandare(ANVANDARE_TYP_ID, "H123456"));
      return new InformationsaccessResponse<>(new Data(HANDLAGGNING_ID, new Kund("Anna", "Svensson")),
            informationsaccess);
   }
}
