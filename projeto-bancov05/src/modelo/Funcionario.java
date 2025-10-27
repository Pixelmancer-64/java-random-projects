package modelo;
public class Funcionario {
    protected String nome;
    protected double salario;

    public Funcionario(String nome) {
        this.setNome(nome);
    }

    //comportamento
    public double getBonificacaoNatalina(){
        return this.salario * 0.10;  
    }
    //Métodos get e set (métodos acessores, getters and setters)

    public String getNome() {
        return this.nome;
    }

    public final void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return this.salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    

    
}
