package rosario.url_shortener.infrastruct.adapter.input.response;

import java.time.LocalDate;

public record UrlMappingResponse(String shortUrl, LocalDate expedirDate) {
} 