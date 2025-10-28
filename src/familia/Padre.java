package familia;

/**
 * Clase Padre que hereda de Abuelo.
 */
public class Padre extends Abuelo { // <-- HERENCIA

    // Atributo específico de Padre, como en el UML
    private Abuelo padre; 

    // Constructor
    public Padre(String nombres, String apellidos, int edad, String direccion, int anioNacimiento, Abuelo padre) {
        // 1. Llama al constructor de la clase 'super' (Abuelo) 
        //    para inicializar los atributos heredados.
        super(nombres, apellidos, edad, direccion, anioNacimiento);
        
        // 2. Inicializa el atributo propio de esta clase
        this.padre = padre;
    }

    // Getters y Setters para el nuevo atributo
    public Abuelo getPadre() {
        return padre;
    }

    public void setPadre(Abuelo padre) {
        this.padre = padre;
    }

    /**
     * Sobrescribe el método imprimir para añadir la nueva información.
     */
    @Override
    public void imprimir() {
        System.out.println("--- Datos Padre ---");
        // 1. Llama al 'toString()' de esta clase (que incluye al padre)
        System.out.println(this.toString());
    }
    
    /**
     * Sobrescribe toString() para incluir la info del padre
     * y la info de la clase base (Abuelo).
     */
    @Override
    public String toString() {
        // 'super.toString()' obtiene el String de la clase Abuelo
        return super.toString() + "\n" +
               "Padre (Abuelo): " + (padre != null ? padre.getNombres() : "N/A");
    }
}