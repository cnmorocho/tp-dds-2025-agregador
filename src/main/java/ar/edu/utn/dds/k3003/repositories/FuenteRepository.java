package ar.edu.utn.dds.k3003.repositories;

import java.util.List;
import java.util.Optional;

import ar.edu.utn.dds.k3003.domain.Fuente;

public interface FuenteRepository {
    Fuente save(Fuente fuente);
    List<Fuente> findAll();
    Optional<Fuente> findById(Long id);
}
