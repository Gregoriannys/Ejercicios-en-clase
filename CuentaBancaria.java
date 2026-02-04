public class CuentaBancaria{

    private double saldo;
    private String numeroCuenta;

    public CuentaBancaria(String numeroCuenta, double saldo){
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;

    }

    public void depositar(double monto){
        if (monto > 0){
            saldo += monto;
        }

    }

    public void retirar(double monto){
        if(monto > 0 && monto <= saldo){
            saldo -= monto;

        }

    }

    public double getSaldo(){
        return saldo;
    }



    
}