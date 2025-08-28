package ar.edu.utn.dds.k3003.repositories;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import ar.edu.utn.dds.k3003.domain.EstrategiaConsenso;

@Repository
@Profile("test")
public class InMemoryEstrategiaConsensoRepository implements EstrategiaConsensoRepository {
    private final List<EstrategiaConsenso> estrategiasConsenso;

    public InMemoryEstrategiaConsensoRepository() {
        this.estrategiasConsenso = new ArrayList<EstrategiaConsenso>();
    }


    @Override
    public EstrategiaConsenso save(EstrategiaConsenso estrategiaConsenso) {
        this.estrategiasConsenso.add(estrategiaConsenso);
        return estrategiaConsenso;
    }

    @Override
    public Optional<EstrategiaConsenso> findById(String id) {
        return this.estrategiasConsenso
                .stream()
                .filter(estrategiaConsenso -> { return Objects.equals(estrategiaConsenso.getNombreColeccion(), id); })
                .findFirst();
    }
}
