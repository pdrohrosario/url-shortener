package rosario.url_shortener.domain.url;

public class DomainCompleteAddressIsNotValidUrlException extends RuntimeException {
  public DomainCompleteAddressIsNotValidUrlException(String message) {
    super(message);
  }
}
