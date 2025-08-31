package rosario.url_shortener.application.ports.useCases;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import rosario.url_shortener.application.ports.output.SaveUrlMappingPort;
import rosario.url_shortener.application.ports.output.UrlBase64EncodePort;
import rosario.url_shortener.domain.url.DomainCompleteAddressException;
import rosario.url_shortener.domain.url.DomainCompleteAddressIsNotValidUrlException;
import rosario.url_shortener.domain.url.UrlMapping;

import java.util.regex.Pattern;

@ExtendWith(MockitoExtension.class)
public class CreateUrlMappingUseCaseTest {

    @InjectMocks
    private CreateUrlMappingUseCase useCase;

    @Mock
    private SaveUrlMappingPort savePort;

    @Mock
    private UrlBase64EncodePort encodePort;
    
    @Test
    void shouldCreateUrlMappingWhenCompleteAddressGiven() {
        Pattern pattern = Pattern.compile(".*/([^/]+)$");
        String completeAddress = "https://www.terra.com.br/";
        UrlMapping newUrlMapping = new UrlMapping(completeAddress);
        newUrlMapping.setId(1L);

        when(savePort.execute(any())).thenReturn(newUrlMapping);
        when(encodePort.execute(newUrlMapping.getId())).thenReturn("23f1");

        String shortUrl = useCase.execute(completeAddress);

        assertNotNull(shortUrl);
        assertTrue(pattern.matcher(shortUrl).find());
    }

    @Test
    void shouldNotCreateUrlMappingWhenCompleteAddressIsBlank() {
        String completeAddress = " ";

        Exception exception = assertThrows(
            DomainCompleteAddressException.class,
            () -> useCase.execute(completeAddress)
        );

        assertEquals("URL completa não pode estar vazia", exception.getMessage());
    }

    @Test
    void shouldNotCreateUrlMappingWhenCompleteAddressIsEmpty() {
        String completeAddress = "";

        Exception exception = assertThrows(
                DomainCompleteAddressException.class,
            () -> useCase.execute(completeAddress)
        );

        assertEquals("URL completa não pode estar vazia", exception.getMessage());
    }

    @Test
    void shouldNotCreateUrlMappingWhenCompleteAddressNotValid() {
        String completeAddress = "htt//terra";

        Exception exception = assertThrows(
                DomainCompleteAddressIsNotValidUrlException.class,
                () -> useCase.execute(completeAddress)
        );

        assertEquals("URL inválida: "+completeAddress, exception.getMessage());
    }
    
}
