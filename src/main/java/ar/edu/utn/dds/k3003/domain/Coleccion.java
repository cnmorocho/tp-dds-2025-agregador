package ar.edu.utn.dds.k3003.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Coleccion {
    private String nombre;
    private String descripcion;
    private CriterioPertenencia criterioPertenencia;

    public Coleccion() {}
    
    public boolean incluye(Hecho hecho) {
        return this.criterioPertenencia.pertenece(hecho);
    }
}
