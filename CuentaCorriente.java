package SistemaBancario;

//hija de padre existente
public class CuentaCorriente extends CuentaBancaria{
    private double comisionPorTransaccion;
    private double limiteSobregiro;

    //metodo hija usando metodo heredado del padre
    public CuentaCorriente(String numeroCuenta, String titular, double saldoActual,
                           double comisionPorTransaccion, double limiteSobregiro) {
        super(numeroCuenta, titular, saldoActual);
        this.comisionPorTransaccion = comisionPorTransaccion;
        this.limiteSobregiro = limiteSobregiro;
    }

    //
    @Override
    public String describir(){
        return super.describir() + " | Comision por transaccion: $" + comisionPorTransaccion;
    }

    @Override
    public double calcularComision(){
        return comisionPorTransaccion;
    }

    @Override
    public void realizarRetiro(double monto){
         double saldoResultante = getSaldo() - monto - comisionPorTransaccion;
         if (saldoResultante < -limiteSobregiro){
             System.out.println("El retio no es posible");
         }else{
             setSaldo(saldoResultante);
         }
    }




}
