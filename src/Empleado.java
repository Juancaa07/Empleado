public class Empleado {

    protected String nombre;
    protected int edad;
    protected double salarioBase;

    public Empleado(){
    }

    public Empleado(String nombre, int edad, double salarioBase){
        this.nombre = nombre;
        this.edad = edad;
        this.salarioBase = salarioBase;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public int getEdad(){
        return edad;
    }

    public void setEdad(int edad){
        this.edad = edad;
    }

    public boolean esMayorDeEdad(){
        return edad >= 18;
    }

    public double getSalarioBase(){
        return salarioBase;
    }

    public double calcularSalario() {
        return salarioBase;
    }

    @Override
    public String toString(){
        return   "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", salario=" + calcularSalario() +
                ", Mayor de edad: " + (esMayorDeEdad() ? "Sí" : "No");
    }

    public void mostrarInfo(){

        System.out.println("nombre" + nombre);
        System.out.println("edad" + edad);
        System.out.println("salarioBase" + salarioBase);
        System.out.println("El sujeto "+ esMayorDeEdad()+ " es mayor de edad");

    }
}