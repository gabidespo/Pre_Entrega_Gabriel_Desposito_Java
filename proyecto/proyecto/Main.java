package proyecto;

import java.util.ArrayList;
import java.util.Scanner;

/*hola profe, voy a comentar para masomenos explicar lo que hace el codigo, es bastante sencillo y parecido a lo que hizo, la verdad es que no tenia muchas ideas y 
tampoco me quiero complicar mucho xq muy clara no la tengo.
Lo que mas me costo fue lo de polimorfismo y herencia para aplicarlo a mi codigo

en ambos casos me ayude un poco con chatgpt porque con el codigo que hicimos en clase me perdi un poco y no anduve con
mucho tiempo para hacer el crud

 */

public class Main {

    private static ArrayList<Pelicula> peliculas = new ArrayList<>(); //creo el array de las pelis
    private static ArrayList<Genero> generos = new ArrayList<>();   //yo cree este array xq pensaba utilizar el override aca, pero finalmente no lo hice
    private static Scanner scanner = new Scanner(System.in); //invoco el scanner
 
    public static void main (String[] ars) {

        /*creo algunos generos para tenerlos por defecto */
    Genero g1 = new Genero("Comedia"); 
    Pelicula p1 = new Pelicula("Matrix", 2000, g1);
    PeliculaComedia p2 = new PeliculaComedia("Loco por Mary", 1500, g1, "Romántico");

    peliculas.add(p1);
    peliculas.add(p2);

    p1.mostrarInfo(); 
    p2.mostrarInfo(); 

    






        int opcion = 0;

        while(opcion != 6){
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1-> crearPelicula(); //utilizo metodos para que el codigo sea mas legible
                case 2-> crearGenero();
                case 3-> listarPeliculas();
                case 4-> actualizarPelicula();
                case 5-> eliminarPelicula();
                case 6 -> System.out.println("Hasta Luego");
            }
        }
    }

    private static void mostrarMenu() { /*aca solamente devuelvo por consola las opciones para el usuario */
        System.out.println("\n***************************");
        System.out.println("\n=== CRUD de Artículos ===");
        System.out.println("1) Crear Pelicula");
        System.out.println("2) Crear Genero");
        System.out.println("3) Listar Peliculas");
        System.out.println("4) Actualizar Pelicula");
        System.out.println("5) Eliminar Pelicula");
        System.out.println("0) Salir");
        System.out.print("Opción: ");
    }

   private static void crearPelicula(){ /*le digo al usuario que cree una pelicula y con el scanner me guardo lo que pone el usuario */
    System.out.print("Ingrese el nombre de la película: ");
    String nombre = scanner.nextLine();

    System.out.print("Ingrese el precio: ");
    double precio = scanner.nextDouble();
    scanner.nextLine(); 


    /*aca use un poquito de ayudin para asignarle el genero a las pelis */
    Genero generoSeleccionado = null;
    if (!generos.isEmpty()) {
        System.out.println("Géneros disponibles:");
        for (Genero g : generos) {
            System.out.println(g.getIdGenero() + ") " + g.getNombreGenero());
        }
        System.out.print("Elegí id de género (0 para omitir): ");
        int idGen = scanner.nextInt();
        scanner.nextLine();
        if (idGen != 0) {
            for (Genero g : generos) {
                if (g.getIdGenero() == idGen) { generoSeleccionado = g; break; }
            }
        }
    }

    peliculas.add(new Pelicula(nombre, precio, generoSeleccionado));
    System.out.println("Película creada. ");
}
    
    private static void crearGenero(){ /*aca es lo mismo que crear pelicula, no se si puedo utilizar el override aca  */
        System.out.println("Ingrese el nombre del genero:");
        String nombre = scanner.nextLine();
        generos.add(new Genero(nombre));
        System.out.println("Categoría creada.");
    }

   private static void listarPeliculas() {
    /*busco con el for si esta la pelicula que quiero mostrar para despues devolver la info */
    
        if (peliculas.isEmpty()) {
            System.out.println(" No hay películas registradas.");
        } else {
            System.out.println("\n LISTADO DE PELÍCULAS:");
            for (Pelicula p : peliculas) {
                p.mostrarInfo(); //aplico polimorfismo
            }
        }
    }



   private static void actualizarPelicula() {
        System.out.print("Id de la película: ");
        int id = scanner.nextInt();   
        scanner.nextLine();           

        for (Pelicula p : peliculas) {
            if (p.getIdPelicula() == id) {
                System.out.print("Nuevo nombre: ");
                String nuevo = scanner.nextLine();
                p.setNombrePelicula(nuevo);
                System.out.println("Actualizada: " + p);
                return;
            }
            
        }

        System.out.println("No se encontró película con id " + id);
    }




    private static void eliminarPelicula(){
        System.out.println("ingrese id de pelicula a eliminar:");
         int id = scanner.nextInt();
          scanner.nextLine();
        boolean eliminar = peliculas.removeIf(p -> p.getIdPelicula() == id);
        System.out.println(eliminar ? "pelicula eliminada." : "No existía ese id.");
    }
}








