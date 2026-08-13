package SistemaBancario;

public class Main {

    public static void main (String[]args){
        CuentaBancaria cuenta1 = new CuentaAhorros("A101010","rhonald",1000000.0,0.5,500000.0);
        CuentaBancaria cuenta2 = new CuentaCorriente("B202020","dayana",800000.0,5000.0,300000.0);
        CuentaBancaria cuenta3 = new CuentaInversion("C303030","libia",2000000.0,8.0,12,50000.0);


        System.out.println(cuenta1.describir());
        System.out.println(cuenta2.describir());
        System.out.println(cuenta3.describir());
        System.out.println("____________________________________");

        System.out.println("cuenta1 " + cuenta1.calcularComision());
        System.out.println("cuenta2 " + cuenta2.calcularComision());
        System.out.println("cuenta3 " + cuenta3.calcularComision());
        System.out.println("____________________________________");

        cuenta1.realizarRetiro(500000);
        cuenta2.realizarRetiro(500000);
        cuenta3.realizarRetiro(500000);

        System.out.println("saldo cuenta1 " + cuenta1.getSaldo());
        System.out.println("saldo cuenta2 " + cuenta2.getSaldo());
        System.out.println("saldo cuenta3 " + cuenta3.getSaldo());
        System.out.println("____________________________________");
    }

    //se uso cuentabancaria como tipo de variable para aprovechar el polimorfismo
    //entendi que el padre puede almacenar objetos de cualqueira de sus hijas-clases.

}
