public class TestaArrays {
    public static void main(String[] args) {
        int[] numeros = new int[5];
        numeros[0] = 10;
        numeros[1] = 25;
        numeros[2] = 45;
        
        Conta[] contas = new Conta[5];
        contas[0] = new Conta();
        contas[0].setNumero(1);
        contas[0].deposita(2000);
        contas[0].setTitular("Fulano");

        Conta c = new Conta();
        c.setNumero(2);
        c.deposita(500);
        contas[2] = c;
        contas[2].setTitular("Beltrano");

    }
}
