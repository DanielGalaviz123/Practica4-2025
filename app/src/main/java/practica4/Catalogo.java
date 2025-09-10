package practica4;

import java.util.ArrayList;

public class Catalogo {
   private ArrayList<Pelicula> peliculas;




    public Catalogo(){
        this.peliculas = new ArrayList<Pelicula>();
    }


    public void agregarPelicula(Pelicula pelicula){
    peliculas.add(pelicula);
    }

    public String getPeliculas() {
    if (peliculas.isEmpty()) {
        return "Vacio";
    }

   
    
    StringBuilder resultado = new StringBuilder();
    for (Pelicula pelicula : peliculas) {
        resultado.append(pelicula.toString()).append("\n");
    }
    return resultado.toString();
    }


    public int getNumeroPeliculas() {
        return peliculas.size();
    }

    public Pelicula buscarPeliculaPorTitulo(String titulo){
        for(Pelicula pelicula : peliculas){
            if(pelicula.getTitulo().equalsIgnoreCase(titulo)){
                return pelicula;
            }
        }
        return null;
    }

   @Override
public String toString() {
    return "Catalogo con " + peliculas.size() + " peliculas:\n" + getPeliculas();
}




}
