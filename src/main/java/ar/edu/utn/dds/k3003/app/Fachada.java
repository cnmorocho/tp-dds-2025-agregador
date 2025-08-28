package ar.edu.utn.dds.k3003.app;

import ar.edu.utn.dds.k3003.domain.EstrategiaConsenso;
import ar.edu.utn.dds.k3003.domain.Fuente;
import ar.edu.utn.dds.k3003.facades.FachadaAgregador;
import ar.edu.utn.dds.k3003.facades.FachadaFuente;
import ar.edu.utn.dds.k3003.facades.dtos.ConsensosEnum;
import ar.edu.utn.dds.k3003.facades.dtos.FuenteDTO;
import ar.edu.utn.dds.k3003.facades.dtos.HechoDTO;
import ar.edu.utn.dds.k3003.repositories.EstrategiaConsensoRepository;
import ar.edu.utn.dds.k3003.repositories.FuenteClient;
import ar.edu.utn.dds.k3003.repositories.FuenteClientImpl;
import ar.edu.utn.dds.k3003.repositories.FuenteRepository;
import ar.edu.utn.dds.k3003.repositories.InMemoryEstrategiaConsensoRepository;
import ar.edu.utn.dds.k3003.repositories.InMemoryFuenteRepository;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Fachada implements FachadaAgregador {

    private final FuenteRepository fuenteRepository;
    private final EstrategiaConsensoRepository estrategiaConsensoRepository;
    private final FuenteClient fuenteClient;

    private final Map<String, FachadaFuente> fachadaFuentes = new HashMap<>();

    protected Fachada() {
        this.fuenteRepository = new InMemoryFuenteRepository();
        this.estrategiaConsensoRepository = new InMemoryEstrategiaConsensoRepository();
        this.fuenteClient = new FuenteClientImpl(new org.springframework.web.client.RestTemplate());
    }

    @Autowired
    public Fachada(FuenteRepository fuenteRepository, EstrategiaConsensoRepository estrategiaConsensoRepository, FuenteClient fuenteClient) {
        this.fuenteRepository = fuenteRepository;
        this.estrategiaConsensoRepository = estrategiaConsensoRepository;
        this.fuenteClient = fuenteClient;
    }

    @Override
    public FuenteDTO agregar(FuenteDTO fuenteDTO) {
        Fuente fuente = new Fuente();
        fuente.setNombre(fuenteDTO.nombre());
        fuente.setDireccion(fuenteDTO.endpoint());
        Fuente nuevaFuente = this.fuenteRepository.save(fuente);
        return new FuenteDTO(nuevaFuente.getId().toString(), nuevaFuente.getNombre(), nuevaFuente.getDireccion());
    }

    @Override
    public List<FuenteDTO> fuentes() {
        List<FuenteDTO> fuentes = this.fuenteRepository
                .findAll()
                .stream()
                .map(fuente -> new FuenteDTO(fuente.getId().toString(), fuente.getNombre(), fuente.getDireccion()))
                .toList();
        if (fuentes.isEmpty()) {
            throw new NoSuchElementException();
        }
        return fuentes;
    }

    @Override
    public FuenteDTO buscarFuenteXId(String id) {
        Optional<Fuente> fuente = this.fuenteRepository.findById(Long.parseLong(id));
        return fuente.map(value -> new FuenteDTO(value.getId().toString(), value.getNombre(), value.getDireccion()))
                .orElseThrow(NoSuchElementException::new);
    }

    @Override
    public void setConsensoStrategy(ConsensosEnum consenso, String nombreColeccion) {
        EstrategiaConsenso estrategiaConsenso = new EstrategiaConsenso(nombreColeccion, consenso);
        this.estrategiaConsensoRepository.save(estrategiaConsenso);
    }

    public ConsensosEnum getConsensoStrategy(String nombreColeccion) {
        Optional<EstrategiaConsenso> estrategiaConsenso = this.estrategiaConsensoRepository.findById(nombreColeccion);
        return estrategiaConsenso.map(EstrategiaConsenso::getConsenso).orElse(ConsensosEnum.TODOS);
    }

    @Override
    public List<HechoDTO> hechos(String nombreColeccion) {
        ConsensosEnum consenso = this.getConsensoStrategy(nombreColeccion);
        List<HechoDTO> hechos = fuenteClient.buscarHechosPorColeccion(nombreColeccion);
        // List<HechoDTO> hechos = this.fachadaFuentes.values().stream()
        //         .flatMap(f -> f.buscarHechosXColeccion(nombreColeccion).stream())
        //         .toList();

        Map<String, List<HechoDTO>> agrupados = hechos.stream()
                .collect(Collectors.groupingBy(HechoDTO::titulo));


        return switch (consenso) {
            case TODOS -> agrupados.values().stream()
                            .map(list -> list.get(0))
                            .toList();
            case AL_MENOS_2 ->  agrupados.values().stream()
                        .filter(list -> list.size() >= 2)
                        .map(list -> list.get(0))
                        .toList();
        };
    }

    @Override
    public void addFachadaFuentes(String fuenteId, FachadaFuente fuente) {
        this.fachadaFuentes.put(fuenteId, fuente);
    }
}
