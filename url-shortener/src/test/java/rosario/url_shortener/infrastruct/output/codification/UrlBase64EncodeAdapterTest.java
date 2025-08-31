package rosario.url_shortener.infrastruct.output.codification;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import rosario.url_shortener.infrastruct.adapter.output.codification.UrlBase64EncodeAdapter;

@ExtendWith(MockitoExtension.class)
public class UrlBase64EncodeAdapterTest {

    @InjectMocks
    private UrlBase64EncodeAdapter adapter;

    @Test
    void shoudlEncodeURlWhenIdGiven(){
        Long urlMappingId = 1L;

        String idEncodedBase64 = adapter.execute(urlMappingId);

        assertNotNull(idEncodedBase64);
    }
}
