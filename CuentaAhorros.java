package SistemaBancario;

import java.security.PublicKey;

//hija de padre existente
public class CuentaAhorros extends CuentaBancaria {
    private double tasaInteresMensual;
    private double saldoMinimo;

    //metodo hija usando metodo heredado del padre
    public CuentaAhorros(String numeroCuenta,String titular,
                         double saldo, double tasaInteresMensual,
                         double saldoMinimo){
        super(numeroCuenta,titular,saldo);
        this.tasaInteresMensual = tasaInteresMensual;
        this.saldoMinimo = saldoMinimo;
    }

    //metodo reemplazar metodo heredado del padre
    @Override
    public String describir(){
        return super.describir() + " | tasa mensual:" + tasaInteresMensual + "%";
    }

    //
    @Override
    public double calcularComision(){
        if (getSaldo() >= saldoMinimo){
            return 0.0;
        }
        return 12000.0;
    }


    //
    public void realizarRetiro(double monto, boolean esUrgente){
        if (esUrgente){
            super.realizarRetiro(monto + 2000);
        }else{
            super.realizarRetiro(monto);
        }
    }

    public double calcularInteresMes(){
        return getSaldo() * tasaInteresMensual / 100;
    }
}






