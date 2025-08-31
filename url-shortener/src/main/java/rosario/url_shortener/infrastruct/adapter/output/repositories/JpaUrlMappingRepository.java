package rosario.url_shortener.infrastruct.adapter.output.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rosario.url_shortener.infrastruct.adapter.output.entities.JpaUrlMapping;

@Repository
public interface JpaUrlMappingRepository extends JpaRepository<JpaUrlMapping,Long> {
    @org.springframework.data.jpa.repository.Query("SELECT u.completeAddress FROM JpaUrlMapping u WHERE u.id = :id")
    String findCompleteAddressById(@org.springframework.data.repository.query.Param("id") Long id);
}
