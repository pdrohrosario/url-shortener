package rosario.url_shortener.domain.url;

import java.net.URI;
import java.time.LocalDate;
import java.util.Objects;

public class UrlMapping {
    private Long id;
    private String completeAddress;
    private LocalDate createdAt;

    public UrlMapping(String completeAddress) {
        this(null, validateUrl(completeAddress), LocalDate.now());
    }

    public UrlMapping(Long id, String completeAddress, LocalDate createdAt) {
        this.id = id;
        this.completeAddress = validateUrl(completeAddress);
        this.createdAt = Objects.requireNonNull(createdAt, "Data de criação não pode ser nula");
    }

    private static String validateUrl(String url) {
        if (url.isBlank()) {
            throw new DomainCompleteAddressException("URL completa não pode estar vazia");
        }

        if (!isValidUrl(url)) {
            throw new DomainCompleteAddressIsNotValidUrlException("URL inválida: " + url);
        }
        
        return url;
    }

    private static boolean isValidUrl(String url) {
        try {
            new URI(url).toURL();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompleteAddress() {
        return completeAddress;
    }

    public void setCompleteAddress(String completeAddress) {
        this.completeAddress = completeAddress;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

   
}
