package SistemaBancario;

public class CuentaBancaria{
     private String numeroCuenta;
     private String titular;
     private double saldoActual;

     //contru
    public CuentaBancaria(String numeroCuenta, String titular, double saldoActual) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldoActual = saldoActual;
    }

    //g and s
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    protected double getSaldo() {
         return saldoActual;
    }

    protected void setSaldo(double nuevoSaldo) {
        this.saldoActual = nuevoSaldo;
    }

    //metodo
    public String describir() {
        return " Cuenta: " + numeroCuenta + " Titular: "+ titular + " SaldoActual: " + saldoActual;
    }

    public double calcularComision(){
        return 0.0;
    }

    public void realizarRetiro(double monto){
        setSaldo( getSaldo() - monto);
    }



}


