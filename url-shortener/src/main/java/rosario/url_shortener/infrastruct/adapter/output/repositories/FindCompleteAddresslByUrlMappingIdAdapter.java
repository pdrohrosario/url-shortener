package rosario.url_shortener.infrastruct.adapter.output.repositories;

import org.springframework.stereotype.Component;
import rosario.url_shortener.application.ports.output.FindCompleteAddresslByUrlMappingIdPort;
import rosario.url_shortener.infrastruct.adapter.output.entities.JpaUrlMapping;

@Component
public class FindCompleteAddresslByUrlMappingIdAdapter implements FindCompleteAddresslByUrlMappingIdPort {

    private final JpaUrlMappingRepository repository;

    public FindCompleteAddresslByUrlMappingIdAdapter(JpaUrlMappingRepository repository) {
        this.repository = repository;
    }

    @Override
    public String execute(Long id) {
        JpaUrlMapping urlMapping = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Não foi possível encontrar a URL completa para o ID fornecido: " + id));
        return urlMapping.getCompleteAddress();
    }
}
