package logica;

public class Matriz {

	public double[][] somar( double matrizA[][], double matrizB[][] ){
		int numLinhas = matrizA.length;
		int numColunas = matrizA[0].length;
		double matrizR[][] = new double[numLinhas][numColunas];
		
		for( int i=0; i<numLinhas; i++ )
			for( int j=0; j<numColunas; j++ )
				matrizR[i][j] = matrizA[i][j] + matrizB[i][j];
		
		return matrizR;
	}
	
	public double[][] subtrair( double matrizA[][], double matrizB[][] ){
		int numLinhas = matrizA.length;
		int numColunas = matrizA[0].length;
		double matrizR[][] = new double[numLinhas][numColunas];
		
		for( int i=0; i<numLinhas; i++ )
			for( int j=0; j<numColunas; j++ )
				matrizR[i][j] = matrizA[i][j] - matrizB[i][j];
		
		return matrizR;
	}
	
}
