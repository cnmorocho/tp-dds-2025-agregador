package ar.edu.utn.dds.k3003.domain;

public class CriterioPertenencia {
    private final String categoriaHecho;
    private final String ubicacionHecho;
    private final String fechaHecho;

    public CriterioPertenencia(String categoriaHecho, String ubicacionHecho, String fechaHecho) {
        this.categoriaHecho = categoriaHecho;
        this.ubicacionHecho = ubicacionHecho;
        this.fechaHecho = fechaHecho;
    }

    public boolean pertenece(Hecho hecho) {
        return hecho.getCategoria().equals(categoriaHecho)
                && hecho.getUbicacion().equals(ubicacionHecho)
                && hecho.getFecha().equals(fechaHecho);
    }
}
