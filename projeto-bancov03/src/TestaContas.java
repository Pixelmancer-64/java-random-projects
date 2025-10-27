public class TestaContas {
    public static void main(String[] args) {
        Conta c1 = new Conta();
        c1.setTitular("Fulano");
        c1.setNumero(10);
        c1.deposita(2000);

        Conta c2 = new Conta();
        c2.setTitular("Beltrano");
        c2.setNumero(11);
        c2.deposita(3000);

        System.out.println("A conta numero " + c1.getNumero()
                + " pertente ao cliente" + c1.getTitular() 
                + " e possui saldo R$" + c1.getSaldo() + ".");
        System.out.println();
        System.out.println("A conta numero " + c2.getNumero()
                + " pertente ao cliente" + c2.getTitular() 
                + " e possui saldo R$" + c2.getSaldo() + ".");
    }
}
