package rosario.url_shortener.infrastruct.adapter.output.codification;

import java.util.Base64;

import org.springframework.stereotype.Service;

import rosario.url_shortener.application.ports.output.UrlBase64DecodePort;
import rosario.url_shortener.domain.url.InvalidBase64InputException;

@Service
public class UrlBase64DecodeAdapter implements UrlBase64DecodePort{

    @Override
    public Long execute(String urlMappingIdEncoded) {
        if(urlMappingIdEncoded == null || urlMappingIdEncoded.isBlank()){
            throw new InvalidBase64InputException("O código da url curta não pode ser nulo ou vazio.");
        }
        byte[] decodedBytes = Base64.getDecoder().decode(urlMappingIdEncoded);
        String decodedString = new String(decodedBytes);
        return Long.parseLong(decodedString);
    }
    
}
