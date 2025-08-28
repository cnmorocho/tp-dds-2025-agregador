package ar.edu.utn.dds.k3003.domain;

import ar.edu.utn.dds.k3003.facades.dtos.ConsensosEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "estrategias_consenso")
@Getter
@Setter
public class EstrategiaConsenso {
    @Id
    private String nombreColeccion;
    @Column(nullable = false)
    private ConsensosEnum consenso;

    public EstrategiaConsenso() {}

    public EstrategiaConsenso(String nombreColeccion, ConsensosEnum consenso) {
        this.nombreColeccion = nombreColeccion;
        this.consenso = consenso;
    }
}
