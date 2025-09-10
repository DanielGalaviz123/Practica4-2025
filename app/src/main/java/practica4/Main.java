
package practica4;









public class Main {
   public static void main(String[] args) {

        
        Catalogo catalogo = new Catalogo();

        Pelicula pelicula1 = new Pelicula("oppenheimer", "Christopher Nolan", 2023, "Suspenso", 180);
        Pelicula pelicula2 = new Pelicula("The Batman", "Matt Reeves", 2022, "Accion", 176);
        Pelicula pelicula3 = new Pelicula("Interstellar", "Christopher Nolan", 2014, "Ficcion", 169);

        catalogo.agregarPelicula(pelicula1);
        catalogo.agregarPelicula(pelicula2);
        catalogo.agregarPelicula(pelicula3);

        System.out.println("Catalogo de Peliculas");
        System.out.println(catalogo.getPeliculas());


       

        String tituloBuscado = "oppenheimer";
        Pelicula encontrada = catalogo.buscarPeliculaPorTitulo(tituloBuscado);

        if (encontrada != null) {
            System.out.println("Pelicula encontrada");
            System.out.println(encontrada); 
        } else {
            System.out.println("No existe Pelicula: " + tituloBuscado);
        }

         System.out.println(pelicula1.getTitulo() + "es clasica?" + pelicula1.esClasica());
    }
}
