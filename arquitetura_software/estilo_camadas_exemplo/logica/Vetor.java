package logica;

public class Vetor {
	
	public double[] somar( double vetorA[], double vetorB[] ){
		int tam = vetorA.length;
		double vetorR[] = new double[tam];
		
		for( int i=0; i<tam; i++ )
			vetorR[i] = vetorA[i] + vetorB[i];
		
		return vetorR;
	}
	
	public double[] subtrair( double vetorA[], double vetorB[] ){
		int tam = vetorA.length;
		double vetorR[] = new double[tam];
		
		for( int i=0; i<tam; i++ )
			vetorR[i] = vetorA[i] - vetorB[i];
		
		return vetorR;
	}
	
}
