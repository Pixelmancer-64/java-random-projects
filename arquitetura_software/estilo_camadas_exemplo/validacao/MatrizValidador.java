package validacao;

class MatrizValidador {
	
	public static void validarIgualdadeDeDimensoes( double matrizA[][], double matrizB[][] ) {
		if( matrizA.length != matrizB.length )
			throw new RuntimeException("O número de linhas das matrizes não coincide!");
		else if( matrizA[0].length != matrizB[0].length )
			throw new RuntimeException("O número de colunas das matrizes não coincide!");
	}
	
}
