            import java.util.Scanner;
            import java.util.List;
            import java.util.ArrayList;

            public class Main {
                public static void main(String[] args) {

                    Scanner teclado = new Scanner(System.in);

                    List<Empleado> lstEmpleados = new ArrayList<>();

                    int op;

                    do{

                        System.out.println("1. Crear Empleado administrador");
                        System.out.println("2. Crear Empleado de ventas");
                        System.out.println("3. Crear Empleado por horas");
                        System.out.println("4. mostrar");
                        System.out.println("5. buscar");
                        System.out.println("6. Mostrar solo administrativos");
                        System.out.println("7. Mostrar solo ventas");
                        System.out.println("8. Mostrar solo por horas");
                        System.out.println("0, salir");

                        op = teclado.nextInt();
                        switch (op) {

                            case 1:
                                System.out.println("1.Crear Empleado administrador");

                                System.out.println("Ingrese el Nombre");
                                String nombre1 = teclado.next();

                                System.out.println("Ingrese la edad");
                                int edad1 = teclado.nextInt();

                                System.out.println("Ingrese Salario base ");
                                double salarioBase1 = teclado.nextDouble();

                                System.out.println("Ingrese bonificacion");
                                double bonificacion = teclado.nextDouble();


                                EmpleadoAdministrativo ed1 = new EmpleadoAdministrativo(nombre1, edad1, salarioBase1, bonificacion);
                            lstEmpleados.add(ed1);
                            break;

                        case 2:

                            System.out.println("2.Crear Empleado ventas");

                            System.out.println("Ingrese el Nombre");
                        String nombre2 = teclado.next();

                        System.out.println("Ingrese la edad");
                        int edad2 = teclado.nextInt();

                        System.out.println("Ingrese Salario base ");
                        double salarioBase2 = teclado.nextDouble();

                        System.out.println("Ingrese comosion");
                        double comision = teclado.nextDouble();

                        System.out.println("Ingrese total de ventas");
                        double totalVentas = teclado.nextDouble();

                        EmpleadoVentas eh1 = new EmpleadoVentas(nombre2, edad2, salarioBase2, comision, totalVentas);


                        lstEmpleados.add(eh1);
                        break;

                    case 3:

                        System.out.println("3.Crear Empleado Horas");

                        System.out.println("Ingrese el Nombre");
                        String nombre3 = teclado.next();

                        System.out.println("Ingrese la edad");
                        int edad3 = teclado.nextInt();

                        System.out.println("Ingrese Salario base ");
                        double salarioBase3 = teclado.nextDouble();

                        System.out.println("Ingrese Horas Trabajadas");
                        double horasTrabajadas = teclado.nextDouble();

                        System.out.println("Ingrese Valor Hora");
                        double valorHoras = teclado.nextDouble();

                        EmpleadoHoras el1 = new EmpleadoHoras(nombre3, edad3, salarioBase3, horasTrabajadas, (int) valorHoras);


                        lstEmpleados.add(el1);
                        break;

                    case 4:

                        System.out.println("---- LISTA DE EMPLEADOS ----");

                        for (Empleado e : lstEmpleados) {
                            System.out.println("Nombre: " + e.getNombre());
                            System.out.println("Edad: " + e.getEdad());
                            System.out.println("Salario calculado: " + e.calcularSalario());
                            System.out.println("Mayor de edad: " + (e.esMayorDeEdad() ? "Sí" : "No"));
                            System.out.println("-------------------------");
                        }

                        break;

                    case 5:
                        System.out.println("Ingrese el nombre a buscar :");
                        String buscar = teclado.next();

                        for (Empleado e : lstEmpleados) {
                            if (e.getNombre().equalsIgnoreCase(buscar)) {
                                System.out.println(e);
                            }
                        }
                        break;

                            case 6:

                                System.out.println("--- EMPLEADOS ADMINISTRATIVOS ----");

                                for (Empleado e : lstEmpleados) {
                                    if (e instanceof EmpleadoAdministrativo) {
                                        System.out.println(e);
                                    }
                                }
                                break;

                            case 7:

                                System.out.println("---- EMPLEADOS DE VENTAS ----");

                                for (Empleado e : lstEmpleados) {
                                    if (e instanceof EmpleadoVentas) {
                                        System.out.println(e);
                                    }
                                }
                                break;

                            case 8:

                                System.out.println("---- EMPLEADOS POR HORAS ----");

                                for (Empleado e : lstEmpleados) {
                                    if (e instanceof EmpleadoHoras) {
                                        System.out.println(e);
                                    }
                                }

                                break;

                    case 0 :
                        System.out.println("saliendo del sistema");
                        break;

                    default:
                        System.out.println("Opcion no valida");

                }

            } while (op!=0);
        }
    }