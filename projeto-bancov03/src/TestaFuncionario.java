public class TestaFuncionario {
    
    public static void main(String[] args) {
        Funcionario denzel = new Funcionario();
        denzel.setNome("Denzel Vianna");
        denzel.setDepartamento("ferrado");
        denzel.setSalario(150);

        denzel.aumentarSalario(50);
        denzel.mostrarDados();
    }
}
