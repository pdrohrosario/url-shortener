package rosario.url_shortener.domain.url;

public class DomainCompleteAddressException extends RuntimeException {
    public DomainCompleteAddressException(String message) {
        super(message);
    }
}
