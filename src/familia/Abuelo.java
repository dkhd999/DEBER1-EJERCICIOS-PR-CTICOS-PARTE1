package familia;

/**
 * Clase base que representa al Abuelo.
 * @author Dh
 */
public class Abuelo implements Familia {

    // --- ATRIBUTOS PROTEGIDOS ---
    // Usamos 'protected' para que las clases hijas (Padre, Nieto) 
    // puedan heredar y acceder a estos atributos.
    protected String nombres;
    protected String apellidos;
    protected int edad;
    protected String direccion;
    protected int anioNacimiento;

    public Abuelo() {
    }

    // Constructor parametrizado
    public Abuelo(String nombres, String apellidos, int edad, String direccion, int anioNacimiento) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.edad = edad;
        this.direccion = direccion;
        this.anioNacimiento = anioNacimiento;
    }

    // --- GETTERS Y SETTERS ---
    // (Añadidos los que faltaban y mantenidos los existentes)

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    // Método faltante añadido
    public int getEdad() {
        return edad;
    }

    // Método faltante añadido
    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getAnioNacimiento() {
        return anioNacimiento;
    }

    public void setAnioNacimiento(int anioNacimiento) {
        this.anioNacimiento = anioNacimiento;
    }
    
    /**
     * Método para mostrar los datos, como pide el UML.
     * Implementa el método de la interfaz Familia.
     */
    @Override
    public void imprimir() {
        // Imprime la información usando el método toString()
        System.out.println("--- Datos Abuelo ---");
        System.out.println(this.toString());
    }

    /**
     * Sobrescritura de toString() para representar el objeto como String.
     * (Corregido 'string' por 'String')
     */
    @Override
    public String toString() {
        return "Nombres: " + nombres + "\n" +
               "Apellidos: " + apellidos + "\n" +
               "Edad: " + edad + "\n" +
               "Direccion: " + direccion + "\n" +
               "Año Nacimiento: " + anioNacimiento;
    }
}
    
   
