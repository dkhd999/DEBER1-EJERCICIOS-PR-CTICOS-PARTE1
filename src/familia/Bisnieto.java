package familia;

/**
 * Clase Bisnieto que hereda de Nieto.
 */
public class Bisnieto extends Nieto { // <-- HERENCIA

    // Atributos específicos de Bisnieto
    private Nieto padre;
    private String Attribute1; // Asumiendo String para 'Attribute1'

    // Constructor
    public Bisnieto(String nombres, String apellidos, int edad, String direccion, int anioNacimiento, Padre padreDelNieto, Nieto padre, String attribute1) {
        // 1. Llama al constructor 'super' (Nieto)
        super(nombres, apellidos, edad, direccion, anioNacimiento, padreDelNieto);
        
        // 2. Inicializa atributos propios
        this.padre = padre;
        this.Attribute1 = attribute1;
    }
    
    // Constructor alternativo (más simple)
    public Bisnieto(String nombres, String apellidos, int edad, String direccion, int anioNacimiento, Nieto padre, String attribute1) {
        // Llama al constructor de Nieto, pasando el 'padre' de ese nieto
        super(nombres, apellidos, edad, direccion, anioNacimiento, (padre != null ? padre.getPadre() : null));
        this.padre = padre;
        this.Attribute1 = attribute1;
    }

    // Getters y Setters
    public Nieto getPadre() {
        return padre;
    }

    public void setPadre(Nieto padre) {
        this.padre = padre;
    }

    public String getAttribute1() {
        return Attribute1;
    }

    public void setAttribute1(String attribute1) {
        Attribute1 = attribute1;
    }

    @Override
    public void imprimir() {
        System.out.println("--- Datos Bisnieto ---");
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        // 'super.toString()' obtiene el String de la clase Nieto
        return super.toString() + "\n" +
               "Padre (Bisnieto): " + (padre != null ? padre.getNombres() : "N/A") + "\n" +
               "Attribute1: " + Attribute1;
    }
}