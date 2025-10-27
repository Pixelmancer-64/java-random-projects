public class Conta {
    private int numero;
    private String titular;
    private double saldo;

    public void setNumero(int numero) {
        if (numero < 1)
            return;// Early return
        this.numero = numero;
    }

    public int getNumero() {
        return this.numero;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getTitular() {
        return this.titular;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public boolean saca(double valor) {
        // valor = valor + 0.10;
        if (valor > this.saldo || valor <= 0)
            return false;
        else {
            this.saldo -= valor;
            return true;
        }
    }

    public boolean deposita(double valor) {
        if (valor <= 0) {
            return false;
        }
        this.saldo += valor;
        return true;
    }

    public boolean transferePara(Conta contaDestino, double valor) {
        // Conta contaOrigem = this;
        if (!this.saca(valor))
            return false;
        if (!contaDestino.deposita(valor))
            return false;
        return true;
    }

    public void mostrarDados() {
        System.out.println("Numero: " + this.getNumero());
        System.out.println("Saldo: R$: " + this.getSaldo());
        System.out.println("Titular: "+this.titular);
    }
}
