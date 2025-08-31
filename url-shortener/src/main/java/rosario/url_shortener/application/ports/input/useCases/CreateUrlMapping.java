package rosario.url_shortener.application.ports.input.useCases;

public interface CreateUrlMapping {
    public String execute(String completeUrl);
}
