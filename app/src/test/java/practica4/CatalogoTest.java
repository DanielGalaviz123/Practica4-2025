package practica4;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class CatalogoTest {

    private Catalogo catalogo;
    private Pelicula pelicula1;
    private Pelicula pelicula2;

    @BeforeEach
    void setUp() {
        catalogo = new Catalogo();
        pelicula1 = new Pelicula("Oppenheimer", "Christopher Nolan", 2023, "Suspenso", 180);
        pelicula2 = new Pelicula("Interstellar", "Christopher Nolan", 2014, "Ciencia Ficcion", 169);
    }

    @Test
    void testAgregarPelicula() {
    assertEquals(0, catalogo.getNumeroPeliculas());
    
    catalogo.agregarPelicula(pelicula1);
    assertEquals(1, catalogo.getNumeroPeliculas());
    
    catalogo.agregarPelicula(pelicula2);
    assertEquals(2, catalogo.getNumeroPeliculas());
    }


    @Test
    void testBuscarPeliculaPorTitulo() {
        catalogo.agregarPelicula(pelicula1);
        catalogo.agregarPelicula(pelicula2);

        Pelicula encontrada = catalogo.buscarPeliculaPorTitulo("oppenheimer"); 
        
        assertEquals("Oppenheimer", encontrada.getTitulo());

        Pelicula noEncontrada = catalogo.buscarPeliculaPorTitulo("Avatar");
        
    }

    @Test
    void testGetPeliculas() {
        assertEquals("Vacio", catalogo.getPeliculas(), "Un catalogo vacio deberia devolver 'Vacio'");

        catalogo.agregarPelicula(pelicula1);
        catalogo.agregarPelicula(pelicula2);

        String lista = catalogo.getPeliculas();
        assertTrue(lista.contains("Oppenheimer"), "Deberia incluir Oppenheimer en la lista");
        assertTrue(lista.contains("Interstellar"), "Deberia incluir Interstellar en la lista");
    }
}
