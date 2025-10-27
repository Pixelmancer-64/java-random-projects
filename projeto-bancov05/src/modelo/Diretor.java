package modelo;

public class Diretor extends Gerente{

    public Diretor(String nome) {
        super(nome);
    }

    @Override
    public double getBonificacaoNatalina() {
        return super.salario * 0.50;
    }
    
}
