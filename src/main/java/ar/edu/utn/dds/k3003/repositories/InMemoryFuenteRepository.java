package ar.edu.utn.dds.k3003.repositories;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import ar.edu.utn.dds.k3003.domain.Fuente;

@Repository
@Profile("test")
public class InMemoryFuenteRepository implements FuenteRepository {
    private final List<Fuente> fuentes;
    private Long contadorId;

    public InMemoryFuenteRepository() {
        this.fuentes = new ArrayList<Fuente>();
        this.contadorId = 0L;
    }

    @Override
    public Fuente save(Fuente fuente) {
        this.contadorId = this.contadorId + 1;
        fuente.setId(this.contadorId);
        this.fuentes.add(fuente);
        return fuente;
    }

    @Override
    public List<Fuente> findAll() {
        return this.fuentes;
    }

    @Override
    public Optional<Fuente> findById(Long id) {
        return this.fuentes
                .stream()
                .filter(fuente -> { return Objects.equals(fuente.getId(), id); })
                .findFirst();
    }
}
