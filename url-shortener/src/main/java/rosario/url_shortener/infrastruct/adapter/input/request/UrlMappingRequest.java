package rosario.url_shortener.infrastruct.adapter.input.request;

import jakarta.validation.constraints.NotBlank;

public record UrlMappingRequest(@NotBlank(message = "The url is a required field") String url) {
}