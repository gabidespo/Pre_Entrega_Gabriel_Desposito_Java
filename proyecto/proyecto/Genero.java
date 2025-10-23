package proyecto;


/*aca unicamente creo el genero con sus atributos y hago un setter y getters */
public class Genero {
    private int id;
    private String nombre;

    private static int contador = 1;

    public Genero(){}

    public Genero(String nombre) {
        this.id = contador++;
        this.nombre = nombre;
    }

    public int getIdGenero() {
        return id;
    }

    public String getNombreGenero() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }








}
