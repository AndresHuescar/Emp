public class Emp {
    // Atributos privados: encapsulamiento para proteger los datos
    private String nombre;
    private double salario;
    private String departamento;

    // Constructor
    public Emp(String nombre, double salario, String departamento) {
        this.nombre = nombre;       // Inicializa el nombre
        setSalario(salario);        // Usa el setter para validar el salario
        this.departamento = departamento; // Inicializa el departamento
    }
    // Getter y Setter del nombre
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    // Getter y Setter del salario con validación
    public double getSalario() { return salario; }
    public void setSalario(double salario) {
        if (salario >= 0) {         // Solo se permite salario positivo
            this.salario = salario;
        } else {
            System.out.println("El salario no puede ser negativo.");
        }
    }

    // Getter y Setter del departamento
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    // Metodo para mostrar la información del empleado
    public void mostrarInfo() {
        System.out.println("Empleado: " + nombre + " | Salario: " + salario + " | Departamento: " + departamento);
    }
}
