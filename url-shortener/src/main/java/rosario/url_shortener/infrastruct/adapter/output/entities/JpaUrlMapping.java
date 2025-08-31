package rosario.url_shortener.infrastruct.adapter.output.entities;

import jakarta.persistence.*;
import rosario.url_shortener.domain.url.UrlMapping;

import java.time.LocalDate;

@Table(name="urls")
@Entity
public class JpaUrlMapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "complete_address", nullable = false)
    private String completeAddress;

    @Column(name = "created_at", nullable = false)
    private LocalDate createdAt;

    public JpaUrlMapping(UrlMapping urlMapping){
        this.completeAddress = urlMapping.getCompleteAddress();
        this.createdAt = urlMapping.getCreatedAt();
    }

    public JpaUrlMapping() {
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public String getCompleteAddress() {
        return completeAddress;
    }

    public void setCompleteAddress(String completeAddress) {
        this.completeAddress = completeAddress;
    }
    
    
}   
