package rosario.url_shortener.infrastruct.adapter.input;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import rosario.url_shortener.application.ports.input.useCases.GetCompleteAddressFromUrlMapping;

import java.net.URI;


@RestController
public class RedirectController {

    private final GetCompleteAddressFromUrlMapping getCompleteUrl;
    
    public RedirectController(GetCompleteAddressFromUrlMapping getCompleteUrl) {
        this.getCompleteUrl=getCompleteUrl;
    }

    @GetMapping("/{urlMappingIdEncoded}")
    public ResponseEntity<Void> redirect(@PathVariable @Valid() @NotBlank(message="O código após \"/\" é obrigatório.") String urlMappingIdEncoded) {

        String completeUrl = getCompleteUrl.execute(urlMappingIdEncoded);

        return ResponseEntity.status(HttpStatus.SEE_OTHER)
                .location(URI.create(completeUrl))
                .build();
    }
    
}