package ar.edu.utn.dds.k3003.app;

import ar.edu.utn.dds.k3003.facades.FachadaAgregador;
import ar.edu.utn.dds.k3003.facades.FachadaFuente;
import ar.edu.utn.dds.k3003.facades.dtos.ConsensosEnum;
import ar.edu.utn.dds.k3003.facades.dtos.FuenteDTO;
import ar.edu.utn.dds.k3003.facades.dtos.HechoDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.NoSuchElementException;

public class FachadaTest {
    FachadaAgregador fachadaAgregador;

    @BeforeEach
    public void setUp() {
        fachadaAgregador = new Fachada();
    }

    @Nested
    @DisplayName("Agregar fuentes")
    class AgregarFuentesTests {
        @Test
        @DisplayName("debería retornar una fuente con un id nuevo")
        void testAgregar() {
            FuenteDTO fuenteAAgregar = new FuenteDTO("3", "nombre", "endpoint");
            FuenteDTO fuenteAgregada = fachadaAgregador.agregar(fuenteAAgregar);
            Assertions.assertNotNull(fuenteAgregada);
            Assertions.assertNotEquals(fuenteAgregada.id(), fuenteAAgregar.id());
        }
    }

    @Nested
    @DisplayName("Obtener fuentes")
    class ObtenerFuentesTests {
        @Test
        @DisplayName("debería retornar todas las fuentes agregadas")
        void testObtenerFuentes() {
            FuenteDTO fuente1 = new FuenteDTO("1", "fachada1", "endpoint1");
            FuenteDTO fuente2 = new FuenteDTO("2", "fachada2", "endpoint2");
            fachadaAgregador.agregar(fuente1);
            fachadaAgregador.agregar(fuente2);

            List<FuenteDTO> fuentes = fachadaAgregador.fuentes();
            Assertions.assertNotNull(fuentes);
            Assertions.assertEquals(2, fuentes.size());
            Assertions.assertEquals(fuentes.get(0).nombre(), fuente1.nombre());
            Assertions.assertEquals(fuentes.get(0).endpoint(), fuente1.endpoint());
            Assertions.assertEquals(fuentes.get(1).nombre(), fuente2.nombre());
            Assertions.assertEquals(fuentes.get(1).endpoint(), fuente2.endpoint());
        }

        @Test
        @DisplayName("debería lanzar error cuando no existen fuentes")
        void testLanzarErrorCuandoNoExistenFuentes() {
            Assertions.assertThrowsExactly(NoSuchElementException.class, () -> fachadaAgregador.fuentes());
        }
    }

    @Nested
    @DisplayName("Buscar fuente por id")
    class BuscarFuentePorIdTests {
        @Test
        @DisplayName("debería encontrar la fuente con un id valido")
        void testBuscarFuentePorId() {
            FuenteDTO fuente1 = new FuenteDTO("1", "fachada1", "endpoint1");
            FuenteDTO fuenteAgregada = fachadaAgregador.agregar(fuente1);
            Assertions.assertNotNull(fuenteAgregada);

            FuenteDTO fuenteEncontrada = fachadaAgregador.buscarFuenteXId(fuenteAgregada.id());
            Assertions.assertNotNull(fuenteEncontrada);
            Assertions.assertEquals(fuenteAgregada.id(), fuenteEncontrada.id());
        }

        @Test
        @DisplayName("debería lanzar NoSuchElementException cuando no encuentra a la fuente")
        void testLanzarErrorCuandoNoExistenFuente() {
            Assertions
                    .assertThrowsExactly(NoSuchElementException.class, () -> fachadaAgregador.buscarFuenteXId("1"));
        }
    }

    @Nested
    @DisplayName("Establecer consenso")
    @ExtendWith({MockitoExtension.class})
    class ObtenerHechosTests {
        @Mock
        FachadaFuente fachadaFuente1;
        @Mock
        FachadaFuente fachadaFuente2;

        private void inicializarFuentes(ConsensosEnum consenso) {
            FuenteDTO fuenteDTO1 = fachadaAgregador.agregar(new FuenteDTO("", "carleto", "123"));
            fachadaAgregador.addFachadaFuentes(fuenteDTO1.id(), this.fachadaFuente1);
            FuenteDTO fuenteDTO2 = fachadaAgregador.agregar(new FuenteDTO("", "carleto", "123"));
            fachadaAgregador.addFachadaFuentes(fuenteDTO2.id(), this.fachadaFuente2);
            fachadaAgregador.setConsensoStrategy(consenso, "1");
            Mockito.when(this.fachadaFuente1.buscarHechosXColeccion("1")).thenReturn(List.of(new HechoDTO("1", "1", "a"), new HechoDTO("2", "1", "b"), new HechoDTO("3", "1", "c")));
            Mockito.when(this.fachadaFuente2.buscarHechosXColeccion("1")).thenReturn(List.of(new HechoDTO("4", "1", "a"), new HechoDTO("5", "1", "b"), new HechoDTO("6", "1", "d")));
        }

        @Test
        @DisplayName("debería obtener todos los hechos por coleccion")
        void testObtenerTodosLosHechos() {
            this.inicializarFuentes(ConsensosEnum.TODOS);
            List<String> titulosHechos = fachadaAgregador.hechos("1").stream().map(HechoDTO::titulo).toList();
            Assertions.assertEquals(4, titulosHechos.size());
            Assertions.assertTrue(titulosHechos.containsAll(List.of("a", "b", "c", "d")));
        }

        @Test
        @DisplayName("debería obtener los hechos que tienen al menos dos instancias")
        void testObtenerTodosLosHechosQueTienenAlMenosDosInstancias() {
            this.inicializarFuentes(ConsensosEnum.AL_MENOS_2);
            List<String> titulosHechos = fachadaAgregador.hechos("1").stream().map(HechoDTO::titulo).toList();
            Assertions.assertEquals(2, titulosHechos.size());
            Assertions.assertTrue(titulosHechos.containsAll(List.of("a", "b")));
        }

    }
}
