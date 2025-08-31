package rosario.url_shortener.domain.url;

public class UrlMappingIdEncodedException extends RuntimeException{
    public UrlMappingIdEncodedException(String message) {
        super(message);
    }
}
