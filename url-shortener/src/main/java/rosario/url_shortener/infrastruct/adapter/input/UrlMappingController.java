package rosario.url_shortener.infrastruct.adapter.input;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import rosario.url_shortener.application.ports.input.useCases.CreateUrlMapping;
import rosario.url_shortener.infrastruct.adapter.input.request.UrlMappingRequest;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
public class UrlMappingController {

    private final CreateUrlMapping createShortUrl;

    public UrlMappingController(CreateUrlMapping createShortUrl) {
        this.createShortUrl = createShortUrl;
    }

    @PostMapping("/create")
    public ResponseEntity<String> createShortUrl(@RequestBody @Valid UrlMappingRequest request) {
        return new ResponseEntity<>(createShortUrl.execute(request.url()), HttpStatusCode.valueOf(201));
    }

}