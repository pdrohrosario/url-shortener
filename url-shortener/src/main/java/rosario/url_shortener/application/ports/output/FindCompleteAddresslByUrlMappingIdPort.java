package rosario.url_shortener.application.ports.output;

public interface FindCompleteAddresslByUrlMappingIdPort {
    String execute(Long id);
}
