import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String nombreCliente = "Carmen San Diego";
        String tipoCuenta = "Sueldo";
        double saldoCuenta = 1500.50;
        double montoRetiro = 0;
        double montoDeposito = 0;
        int opcion = 0;
        String msg = "";

        Scanner entradaDatos = new Scanner(System.in);

        System.out.println();
        System.out.println("*************************************************");
        System.out.println("Bienvenido a \"Mi Banca Digital\"");
        System.out.println("*************************************************");

        System.out.println();
        System.out.println("Nombre del cliente: " + nombreCliente);
        System.out.println("Tipo de cuenta: " + tipoCuenta);
        System.out.println(String.format("Saldo disponible: $ %.2f", saldoCuenta));

        do {
            System.out.println();
            System.out.println("*************************************************");
            System.out.println("** Escriba el número de la opción deseada **");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Retirar");
            System.out.println("3 - Depositar");
            System.out.println("9 - Salir");

            System.out.println();
            System.out.print("Opcion: ");
            opcion = entradaDatos.nextInt();

            switch (opcion) {
                case 1:
                    msg = String.format("Saldo disponible: $ %.2f", saldoCuenta);
                    System.out.println(msg);
                    break;
                case 2:
                    System.out.print("Escriba el monto de retiro: $ ");
                    montoRetiro = entradaDatos.nextDouble();

                    if (montoRetiro <= saldoCuenta) {
                        saldoCuenta -= montoRetiro;
                        msg = String.format("Saldo disponible: $ %.2f", saldoCuenta);
                        System.out.println(msg);
                    } else {
                        msg = String.format("El monto de retiro excede a su saldo disponible $ %.2f", saldoCuenta);
                        System.out.println(msg);
                    }
                    break;
                case 3:
                    System.out.print("Escriba el monto de deposito: $ ");
                    montoDeposito = entradaDatos.nextDouble();
                    saldoCuenta += montoDeposito;

                    msg = String.format("Saldo disponible: $ %.2f",saldoCuenta);
                    System.out.println(msg);
                    break;
                case 9:
                    System.out.println("Gracias por usar este programa, vuelva pronto !");
                    break;
                default:
                    System.out.println("Lo siento, pero la opción que has ingresado no existe en el menú");
            }
        } while (opcion != 9);
    }
}