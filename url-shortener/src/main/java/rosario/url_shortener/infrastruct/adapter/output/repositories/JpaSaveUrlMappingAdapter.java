package rosario.url_shortener.infrastruct.adapter.output.repositories;

import org.springframework.stereotype.Component;
import rosario.url_shortener.application.ports.output.SaveUrlMappingPort;
import rosario.url_shortener.domain.url.UrlMapping;
import rosario.url_shortener.infrastruct.adapter.output.entities.JpaUrlMapping;

@Component
public class JpaSaveUrlMappingAdapter implements SaveUrlMappingPort {

    private final JpaUrlMappingRepository repository;

    public JpaSaveUrlMappingAdapter(JpaUrlMappingRepository repository) {
        this.repository = repository;
    }

    @Override
    public UrlMapping execute(UrlMapping urlMapping) {
        JpaUrlMapping jpaUrlMapping = new JpaUrlMapping(urlMapping);
        this.repository.save(jpaUrlMapping);
        return new UrlMapping(jpaUrlMapping.getId(), jpaUrlMapping.getCompleteAddress(), jpaUrlMapping.getCreatedAt());
    }

    
}
