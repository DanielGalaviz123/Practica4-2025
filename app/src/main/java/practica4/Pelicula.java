package practica4;


public class Pelicula{


    
private String titulo;
private String director;
private int añoEstreno;
private String genero;
private int duracion;


public Pelicula(String titulo,String director,int añoEstreno,String genero, int duracion){
this.titulo=titulo;
this.director=director;
this.añoEstreno=añoEstreno;
this.genero=genero;
this.duracion=duracion;
}

public String getInformacion(){
    return "Titulo: " + titulo +", Director: " + director +", Año de estreno: " + añoEstreno +", Genero: " + genero +", Duracion: " + duracion + " minutos";
}

public boolean esClasica(){
    int diferenciaAños = 2025-añoEstreno;
    if(diferenciaAños>=25){
        return true;
    } else{
        return false;
    }

}

@Override
public String toString() {
    return "Pelicula Titulo:'" + titulo + "', Director:'" + director + "', Año de estreno:" + añoEstreno + ", Genero:'" + genero + "', Duracion:" + duracion + "";
}

//setters
public void setTitulo(String titulo){
    this.titulo=titulo;
}

public void setDirector(String director){
    this.director=director;
}

public void setAñoEstreno(int añoEstreno){
    this.añoEstreno=añoEstreno;
}

public void setGenero(String genero){
    this.genero=genero;
}

public void setDuracion(int duracion){
    this.duracion=duracion;
}

//getters

public String getTitulo(){
    return titulo;
}

public String getDirector(){
    return director;
}

public int getAñoEstreno(){
    return añoEstreno;
}

public String getGenero(){
    return genero;
}

public int getDuracion(){
    return duracion;
}


}