public class Cuenta {
    private String numero;
    private String titular;
    private float saldo;

    public Cuenta(String numero, String titular, float saldo){
        this.numero=numero;
        this.titular=titular;
        this.saldo=saldo;

    }

    public void setTitular(String titular) {
        this.titular = titular;
    }
    public String getTitular(){
        return titular;
    }public float getSaldo(){
        return saldo;
    }
    public void retirar(float cantidad){
        if(cantidad<=0){
            System.out.println("No se puede retirar montos negativos");
        }else {
            if (saldo <= cantidad) {
                saldo=saldo-cantidad;
                System.out.println("Su monto fue retirado correctamente");
                System.out.println("Su nuevo saldo es:"+saldo);
            }else{
                System.out.println("No puede retirar lacantidad");
                System.out.println("Saldo insuficiente");
                System.out.println("Saldo actual:"+getSaldo());
            }
        }
    }
    public void depositar(float cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a depositar debe ser mayor a cero.");
        } else {
            this.saldo += cantidad;
            System.out.println("Depósito realizado con éxito.");
            System.out.println("Has depositado: " + cantidad);
            System.out.println("Su nuevo saldo es: " + this.saldo);
        }
    }
}
