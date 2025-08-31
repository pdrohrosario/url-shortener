package rosario.url_shortener.infrastruct.adapter.output.codification;

import java.util.Base64;

import org.springframework.stereotype.Service;

import rosario.url_shortener.application.ports.output.UrlBase64EncodePort;

@Service
public class UrlBase64EncodeAdapter implements UrlBase64EncodePort{

    @Override
    public String execute(Long urlMappingId) {
        if (urlMappingId == null || urlMappingId < 0) {
            throw new IllegalArgumentException("O id da entidade não pode ser nulo ou vazio.");

        }
        String id = urlMappingId.toString();
        return Base64.getEncoder().encodeToString(id.getBytes());
    }
    
}
