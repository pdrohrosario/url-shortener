package rosario.url_shortener.infrastruct.output.codification;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import rosario.url_shortener.infrastruct.adapter.output.codification.UrlBase64DecodeAdapter;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class UrlBase64DecodeAdapterTest {
    
    @InjectMocks
    private UrlBase64DecodeAdapter adapter;
    
    @Test
    void shoudlDecodeURlWhenUrlEncodedGiven(){
        String urlEncoded = "MQ==";

        Long idUrlMappingDecoded = adapter.execute(urlEncoded);

        assertNotNull(idUrlMappingDecoded);
        assertEquals(1L, (long) idUrlMappingDecoded);
    }
}
