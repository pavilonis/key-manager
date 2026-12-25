package lt.pavilonis.keymanager;

import lt.pavilonis.keymanager.ui.classusage.ScanLogBrief;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.header;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

class WebServiceClientTest {

   @Test
   void configuresAuthenticationAndReadsJsonWithDateTime() {
      var rest = WebServiceClient.createRestTemplate("test", "password");
      var server = MockRestServiceServer.bindTo(rest).build();
      server.expect(requestTo("https://example.test/scanlog"))
            .andExpect(header(HttpHeaders.AUTHORIZATION, "Basic dGVzdDpwYXNzd29yZA=="))
            .andExpect(header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE))
            .andRespond(withSuccess("""
                  [{"dateTime":"2026-01-02T03:04:05","scannerName":"scanner",
                    "cardCode":"123","name":"Example","unknown":"ignored"}]
                  """, MediaType.APPLICATION_JSON));

      ScanLogBrief[] result = rest.getForObject("https://example.test/scanlog", ScanLogBrief[].class);
      assertEquals(1, result.length);
      assertEquals(LocalDateTime.of(2026, 1, 2, 3, 4, 5), result[0].getDateTime());
      assertEquals("scanner", result[0].getScanner());
      assertEquals("123", result[0].getCardCode());
      server.verify();
   }
}
