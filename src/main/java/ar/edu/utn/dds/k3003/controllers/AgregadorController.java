package ar.edu.utn.dds.k3003.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import ar.edu.utn.dds.k3003.dtos.EstrategiaConsensoDTO;
import ar.edu.utn.dds.k3003.facades.FachadaAgregador;
import ar.edu.utn.dds.k3003.facades.dtos.ConsensosEnum;
import ar.edu.utn.dds.k3003.facades.dtos.FuenteDTO;
import ar.edu.utn.dds.k3003.facades.dtos.HechoDTO;

@RestController
public class AgregadorController {

    @Autowired
    private FachadaAgregador fachadaAgregadorService;

    @PostMapping("/fuentes")
    public ResponseEntity<FuenteDTO> agregarFuente(@RequestBody FuenteDTO fuenteDTO) {
        return ResponseEntity.ok(this.fachadaAgregadorService.agregar(fuenteDTO));
    }

    @GetMapping("/fuentes")
    public ResponseEntity<List<FuenteDTO>> obtenerFuentes() {
        return ResponseEntity.ok(this.fachadaAgregadorService.fuentes());
    }

    @GetMapping("/coleccion/{nombre}/hechos")
    public ResponseEntity<List<HechoDTO>> obtenerHechosDeColeccion(@PathVariable("nombre") String nombreColeccion) {
        return ResponseEntity.ok(this.fachadaAgregadorService.hechos(nombreColeccion));
    }

    @PatchMapping("/consenso")
    public ResponseEntity<?> actualizarConsensoDeColeccion(@RequestBody EstrategiaConsensoDTO estrategiaConsensoDTO) {
        String tipo = estrategiaConsensoDTO.tipo().toLowerCase();
        ConsensosEnum consenso;

        switch (tipo) {
            case "todos" -> consenso = ConsensosEnum.TODOS;
            case "almenos2" -> consenso = ConsensosEnum.AL_MENOS_2;
            default -> {
                return ResponseEntity.badRequest()
                    .body("El tipo debe ser 'todos' o 'almenos2'.");
            }
        }

        fachadaAgregadorService.setConsensoStrategy(consenso, estrategiaConsensoDTO.nombreColeccion());
        return ResponseEntity.noContent().build();
    }
}
