package proyecto;


/*aca me ayude un poco para meter herencia y cree un genero nueva que se lo extiendo a pelicula para poder utilizarlo */


public class PeliculaComedia extends Pelicula {

    private String tipoHumor;

    public PeliculaComedia(String nombre, double precio, Genero genero, String tipoHumor) {
        super(nombre, precio, genero); // llama al constructor de Pelicula
        this.tipoHumor = tipoHumor;
    }

    @Override
    public void mostrarInfo() {
        System.out.println(" COMEDIA: " + getNombrePelicula() +
                           " | Humor: " + tipoHumor +
                           " | Precio: $" + getPrecioPelicula());
    }
}