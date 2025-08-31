package rosario.url_shortener.application.ports.useCases;

import org.springframework.stereotype.Service;

import rosario.url_shortener.application.ports.input.useCases.GetCompleteAddressFromUrlMapping;
import rosario.url_shortener.application.ports.output.FindCompleteAddresslByUrlMappingIdPort;
import rosario.url_shortener.application.ports.output.UrlBase64DecodePort;
import rosario.url_shortener.domain.url.UrlMappingIdEncodedException;
import rosario.url_shortener.infrastruct.adapter.output.codification.UrlBase64DecodeAdapter;

@Service
public class GetCompleteAddressFromUrlMappingUseCase implements GetCompleteAddressFromUrlMapping {

    private final FindCompleteAddresslByUrlMappingIdPort getPort;

    private final UrlBase64DecodePort decodeAdapter;

    public GetCompleteAddressFromUrlMappingUseCase(FindCompleteAddresslByUrlMappingIdPort getPort,
            UrlBase64DecodeAdapter decodeAdapter) {
        this.getPort = getPort;
        this.decodeAdapter = decodeAdapter;
    }

    @Override
    public String execute(String urlMappingIdEncoded) {
        if(urlMappingIdEncoded == null || urlMappingIdEncoded.isBlank()){
            throw new UrlMappingIdEncodedException("O código da url é um campo obrigatório para encontrar a url completa.");
        }

        Long urlMappingIdDecoded = decodeAdapter.execute(urlMappingIdEncoded);
        
        return getPort.execute(urlMappingIdDecoded);
    }
}
