package SistemaBancario;

public class CuentaInversion extends CuentaBancaria{
   private double tasaAnual;
   private int plazoMeses;
   private double penalizacionRetiroAnticipado;

    public CuentaInversion(String numeroCuenta, String titular,
                           double saldoActual, double tasaAnual,
                           int plazoMeses, double penalizacionRetiroAnticipado) {
        super(numeroCuenta, titular, saldoActual);
        this.tasaAnual = tasaAnual;
        this.plazoMeses = plazoMeses;
        this.penalizacionRetiroAnticipado = penalizacionRetiroAnticipado;
    }

     @Override
    public String describir(){
        return super.describir() +" | plazo: " + plazoMeses +" meses . tasa anual: " + tasaAnual + "%";
    }

    @Override
    public double calcularComision(){
        return penalizacionRetiroAnticipado;
    }

    @Override
    public void realizarRetiro(double monto){
        double saldoRestante = getSaldo() - monto -penalizacionRetiroAnticipado;
        setSaldo(saldoRestante);
    }

    public  double calcularComision(int mesesTranscurridos){
        if(mesesTranscurridos >= plazoMeses){
            return 0.0;
        }else{
            return  penalizacionRetiroAnticipado;
        }
    }


}
