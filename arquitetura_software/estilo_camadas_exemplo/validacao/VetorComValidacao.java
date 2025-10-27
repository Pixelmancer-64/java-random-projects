package validacao;

import logica.Vetor;

public class VetorComValidacao {
	
	public double[] somar( double vetorA[], double vetorB[] ){
		VetorValidador.validarIgualdadeDeDimensoes(vetorA, vetorB);
		Vetor vl = new Vetor();
		return vl.somar(vetorA, vetorB);
		
	}
	
	public double[] subtrair( double vetorA[], double vetorB[] ){
		VetorValidador.validarIgualdadeDeDimensoes(vetorA, vetorB);
		Vetor vl = new Vetor();
		return vl.subtrair(vetorA, vetorB);
	}
	
}
