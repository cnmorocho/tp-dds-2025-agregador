package ar.edu.utn.dds.k3003.repositories;

import java.util.Optional;

import ar.edu.utn.dds.k3003.domain.EstrategiaConsenso;

public interface EstrategiaConsensoRepository {
    EstrategiaConsenso save(EstrategiaConsenso estrategiaConsenso);
    Optional<EstrategiaConsenso> findById(String id);
}
