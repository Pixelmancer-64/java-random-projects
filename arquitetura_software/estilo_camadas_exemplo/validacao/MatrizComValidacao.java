package validacao;

import logica.Matriz;

public class MatrizComValidacao {
	
	public double[][] somar( double matrizA[][], double matrizB[][] ){
		MatrizValidador.validarIgualdadeDeDimensoes(matrizA, matrizB);
		Matriz ml = new Matriz();
		return ml.somar(matrizA, matrizB);
	}
	
	public double[][] subtrair( double matrizA[][], double matrizB[][] ){
		MatrizValidador.validarIgualdadeDeDimensoes(matrizA, matrizB);
		Matriz ml = new Matriz();
		return ml.subtrair(matrizA, matrizB);
	}
	
}
