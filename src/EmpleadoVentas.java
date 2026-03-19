public class EmpleadoVentas extends Empleado {

    private double totalVentas;
    private  double comision;

    public EmpleadoVentas(){
    }

    public EmpleadoVentas(double totalVentas, double comision){
        this.totalVentas = totalVentas;
        this.comision = comision;
    }

    public EmpleadoVentas(String nombre, int edad, double salarioBase, double comision, double totalVentas){
        super(nombre, edad, salarioBase);
        this.comision = comision;
        this.totalVentas = totalVentas;
    }

    public double getTotalVentas(){
        return totalVentas;
    }

    public void setTotalVentas(double totalVentas){
        this.totalVentas = totalVentas;
    }

    public double getComision(){
        return comision;
    }

    public void setComision(double comision){
        this.comision = comision;
    }

    @Override
    public double calcularSalario(){
        return salarioBase + (comision * totalVentas);
    }
    public void mostrarInfo(){

        System.out.println("nombre" + nombre);
        System.out.println("edad" + edad);
        System.out.println("salarioBase" + salarioBase);
        System.out.println("comision" + comision);
        System.out.println("totalventas" + totalVentas);

    }
}
