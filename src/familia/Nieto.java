package familia;

/**
 * Clase Nieto que hereda de Padre.
 */
public class Nieto extends Padre { // <-- HERENCIA

    // Atributo específico de Nieto, como en el UML
    private Padre padre;

    // Constructor
    public Nieto(String nombres, String apellidos, int edad, String direccion, int anioNacimiento, Abuelo padreDelPadre, Padre padre) {
        // 1. Llama al constructor de la clase 'super' (Padre)
        super(nombres, apellidos, edad, direccion, anioNacimiento, padreDelPadre);
        
        // 2. Inicializa el atributo propio
        this.padre = padre;
    }
    
    // Constructor alternativo si solo nos interesa el padre directo
    public Nieto(String nombres, String apellidos, int edad, String direccion, int anioNacimiento, Padre padre) {
        // Llama al constructor de Padre, pasando el 'padre' de ese padre como 'padre.getPadre()'
        super(nombres, apellidos, edad, direccion, anioNacimiento, (padre != null ? padre.getPadre() : null));
        this.padre = padre;
    }

    // Getters y Setters
    public Padre getPadre() {
        return padre;
    }

    public void setPadre(Padre padre) {
        this.padre = padre;
    }

    @Override
    public void imprimir() {
        System.out.println("--- Datos Nieto ---");
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        // 'super.toString()' obtiene el String de la clase Padre
        return super.toString() + "\n" +
               "Padre (Nieto): " + (padre != null ? padre.getNombres() : "N/A");
    }
}
