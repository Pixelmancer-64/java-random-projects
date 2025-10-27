public class Funcionario {
    private String nome;
    private String departamento;
    private double salario;
    private boolean ativo  = true;

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public double aumentarSalario(int porcentagem){
        float aumento = 1.0f + (porcentagem/100.0f);
        setSalario(getSalario() * aumento);

        return getSalario();
    }

    public void demitir(){
        setAtivo(false);
    }

    

    public void mostrarDados() {

        System.out.println("Nome: " + this.getNome());
        System.out.println("Departamento: " + this.getDepartamento());
        System.out.println("Salário: " + this.getSalario());
        System.out.println("Ativo: " + this.isAtivo());
    }
}
