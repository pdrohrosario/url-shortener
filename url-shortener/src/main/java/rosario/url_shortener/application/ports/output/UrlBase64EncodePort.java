package rosario.url_shortener.application.ports.output;

public interface UrlBase64EncodePort {
    String execute(Long urlMappingId);
}
