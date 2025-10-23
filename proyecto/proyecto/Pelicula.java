package proyecto;
/*creo una clase pelicula con sus atributos para despues hacer getters y setters, al final sobreescribo el metodo de mostrarinfo */
public class Pelicula {

    private int id;
    private String nombre;
    private double precio;
    private Genero genero;

    private static int contador = 1;

    public Pelicula(){}

    public Pelicula(String nombre, double precio, Genero genero) {

        this.id = contador++;
        this.nombre = nombre;
        this.precio = precio;
        this.genero = genero;
    }

    public int getIdPelicula(){
        return id;
    }

    public String getNombrePelicula(){
        return nombre;
    }

    public double getPrecioPelicula(){
        return precio;
    }

    public Genero getGeneroPelicula(){
        return genero;
    }

    public void setNombrePelicula(String nombre) {
        this.nombre = nombre;
    }

        
    public void mostrarInfo() {
    System.out.println("ID: " + id + " |  " + nombre + " | Precio: $" + precio + " | Género: " + 
        (genero != null ? genero.getNombreGenero() : "Sin género"));
}
}


