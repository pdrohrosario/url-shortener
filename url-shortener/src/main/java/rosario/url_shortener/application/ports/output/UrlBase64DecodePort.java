package rosario.url_shortener.application.ports.output;

public interface UrlBase64DecodePort {
    Long execute(String urlMappingIdEncoded);
}
