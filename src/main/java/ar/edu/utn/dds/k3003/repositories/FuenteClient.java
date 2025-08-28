package ar.edu.utn.dds.k3003.repositories;

import java.util.List;

import ar.edu.utn.dds.k3003.facades.dtos.HechoDTO;

public interface FuenteClient {
    List<HechoDTO> buscarHechosPorColeccion(String idColeccion);
}
