package rosario.url_shortener.application.ports.useCases;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import rosario.url_shortener.application.ports.input.useCases.GetCompleteAddressFromUrlMapping;
import rosario.url_shortener.application.ports.output.FindCompleteAddresslByUrlMappingIdPort;
import rosario.url_shortener.application.ports.output.UrlBase64DecodePort;

@ExtendWith(MockitoExtension.class)
public class GetCompleteAddressFromUrlMappingUseCase {

    @InjectMocks
    private GetCompleteAddressFromUrlMapping useCase;

    @Mock
    private FindCompleteAddresslByUrlMappingIdPort getPort;

    @Mock
    private UrlBase64DecodePort encodePort;

    @Test
    void shouldGetCompleteAddressWhenUrlMappingIdEncodedGiven() {
        String urlMappingIdEncoded = "MQ==";
        String completeAddressExpected = "https://www.terra.com.br/";

        when(encodePort.execute(anyString())).thenReturn(1L);
        when(getPort.execute(1L)).thenReturn("https://www.terra.com.br/");

        String completeAddressReturned = useCase.execute(urlMappingIdEncoded);

        assertNotNull(completeAddressReturned);
        assertEquals(completeAddressExpected, completeAddressReturned);
    }    
}
