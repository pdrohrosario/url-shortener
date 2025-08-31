package rosario.url_shortener.domain.url;

public class InvalidBase64InputException extends IllegalArgumentException{
  public InvalidBase64InputException(String message) {
    super(message);
  }
}
