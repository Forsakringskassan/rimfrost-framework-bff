package se.fk.rimfrost.framework.bff.informationsaccess;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@QuarkusTest
class InformationsaccessPublisherQuarkusTest
{
   record Data(String handlaggningId)
   {
   }

   @Inject
   InformationsaccessPublisher publisher;

   @Inject
   ObjectMapper objectMapper;

   @Test
   @DisplayName("FBFF-FR-07.4: Källan är applikationsnamnet när ingen källa är konfigurerad")
   void kalla_defaultsToApplicationName()
   {
      assertEquals("rimfrost-framework-bff", publisher.kalla());
   }

   @Test
   @DisplayName("FBFF-FR-07.1: Regeltjänstens svar kan läsas in som InformationsaccessResponse")
   void response_deserializesFromBackendJson() throws Exception
   {
      var uppgiftId = UUID.randomUUID();
      var regelId = UUID.randomUUID();
      var json = """
            {
              "data": { "handlaggningId": "h-1" },
              "informationsaccess": {
                "uppgiftId": "%s",
                "regelId": "%s",
                "regelVersion": "1",
                "anvandare": { "typId": "t-1", "varde": "H123456" }
              }
            }
            """.formatted(uppgiftId, regelId);

      var response = objectMapper.readValue(json, new TypeReference<InformationsaccessResponse<Data>>()
      {
      });

      assertEquals(new InformationsaccessResponse<>(new Data("h-1"),
            new Informationsaccess(uppgiftId, regelId, "1", new Anvandare("t-1", "H123456"))), response);
   }
}
