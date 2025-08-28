package ar.edu.utn.dds.k3003.repositories;

import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ar.edu.utn.dds.k3003.domain.EstrategiaConsenso;

@Repository
@Profile("!test")
public interface EstrategiaConsensoJpaRepository extends JpaRepository<EstrategiaConsenso, String>, EstrategiaConsensoRepository {
    
}
