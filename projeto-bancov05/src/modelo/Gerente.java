package modelo;
public class Gerente extends Funcionario {

    public Gerente(String nome) {
        super(nome);
    }

    public Gerente(String nome, double salario) {
        this(nome);
        this.setSalario(salario);
    }

    private int senha;

    public boolean autentica(int senhaExterna) {
        if (this.senha == senhaExterna)
            return true;
        return false;
    }

    /*public Gerente() {
        super();
    }*/

    //sobrescrita ou reescrita
    @Override
    public double getBonificacaoNatalina() {
        return this.salario * 0.30;
    }
    // Métodos get e set (métodos acessores, getters and setters

}
