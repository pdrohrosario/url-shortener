package rosario.url_shortener.application.ports.input.useCases;

public interface GetCompleteAddressFromUrlMapping {
    public String execute(String urlMappingIdEncoded);
}
