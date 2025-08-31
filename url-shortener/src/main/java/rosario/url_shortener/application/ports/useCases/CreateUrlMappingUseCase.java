package rosario.url_shortener.application.ports.useCases;

import org.springframework.stereotype.Service;

import rosario.url_shortener.application.ports.input.useCases.CreateUrlMapping;
import rosario.url_shortener.application.ports.output.SaveUrlMappingPort;
import rosario.url_shortener.application.ports.output.UrlBase64EncodePort;
import rosario.url_shortener.domain.url.UrlMapping;

@Service
public class CreateUrlMappingUseCase implements CreateUrlMapping {

    private final SaveUrlMappingPort savePort;

    private final UrlBase64EncodePort encodePort;

    public CreateUrlMappingUseCase(SaveUrlMappingPort savePort, UrlBase64EncodePort encodePort) {
        this.savePort = savePort;
        this.encodePort = encodePort;
    }

    @Override
    public String execute(String completeUrl) {
        UrlMapping urlMapping = new UrlMapping(completeUrl);
        urlMapping = savePort.execute(urlMapping);
        return String.format("http://localhost:8080/%s", encodePort.execute(urlMapping.getId())) ;
    }
}
