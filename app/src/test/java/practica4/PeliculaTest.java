package practica4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PeliculaTest {

    @Test
    public void testConstructorYPersistenciaDatos() {
        Pelicula pelicula1 = new Pelicula("oppenheimer", "Christopher Nolan", 2023, "Suspenso", 180);

        assertEquals("oppenheimer", pelicula1.getTitulo());
        assertEquals("Christopher Nolan", pelicula1.getDirector());
        assertEquals(2023, pelicula1.getAñoEstreno());
        assertEquals("Suspenso", pelicula1.getGenero());
        assertEquals(180, pelicula1.getDuracion());
    }

    @Test
    public void testGetInformacion() {
        Pelicula pelicula2 = new Pelicula("The Batman", "Matt Reeves", 2022, "Accion", 176);

        String infoEsperada = "Titulo: The Batman, Director: Matt Reeves, Año de estreno: 2022, Genero: Accion, Duracion: 176 minutos";
        assertEquals(infoEsperada, pelicula2.getInformacion());
    }

    @Test
    public void testEsClasica() {
        Pelicula pelicula1 = new Pelicula("oppenheimer", "Christopher Nolan", 2023, "Suspenso", 180);
        Pelicula pelicula2 = new Pelicula("The Batman", "Matt Reeves", 2022, "Accion", 176);
        Pelicula pelicula3 = new Pelicula("Interstellar", "Christopher Nolan", 2014, "Ficcion", 169);

        
        assertFalse(pelicula1.esClasica(), "Oppenheimer no es clasica");
        assertFalse(pelicula2.esClasica(), "The Batman no es clasica");
        assertFalse(pelicula3.esClasica(), "Interstellar no es clasica");
    }

    @Test
    public void testToString() {
        Pelicula pelicula3 = new Pelicula("Interstellar", "Christopher Nolan", 2014, "Ficcion", 169);

        String s = pelicula3.toString();
        
        assertTrue(s.contains("Interstellar"), "toString() deberia incluir el titulo");
        assertTrue(s.contains("2014"), "toString() deberia incluir el año");
    }
}
