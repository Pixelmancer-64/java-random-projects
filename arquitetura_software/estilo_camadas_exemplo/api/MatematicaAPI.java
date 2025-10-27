package api;

import validacao.MatrizComValidacao;
import validacao.VetorComValidacao;

public class MatematicaAPI {

	public double[] somarVetores( double vetorA[], double vetorB[] ){
		VetorComValidacao vcv = new VetorComValidacao();
		double vr[] = null;
		try {
			vr = vcv.somar(vetorA, vetorB);
		}catch(Exception e) {
			System.out.println( e.getMessage() );
		}
		return vr;
	}
	
	public double[] subtrairVetores( double vetorA[], double vetorB[] ){
		VetorComValidacao vcv = new VetorComValidacao();
		double vr[] = null;
		try {
			vr = vcv.subtrair(vetorA, vetorB);
		}catch(Exception e) {
			System.out.println( e.getMessage() );
		}
		return vr;
	}
	
	public double[][] somarMatrizes( double matrizA[][], double matrizB[][] ){
		MatrizComValidacao mcv = new MatrizComValidacao();
		double mr[][] = null;
		try {
			mr = mcv.somar(matrizA, matrizB);
		}catch (Exception e) {
			System.out.println( e.getMessage() );
		}
		return mr;
	}
	
	public double[][] subtrairMatrizes( double matrizA[][], double matrizB[][] ){
		MatrizComValidacao mcv = new MatrizComValidacao();
		double mr[][] = null;
		try {
			mr = mcv.subtrair(matrizA, matrizB);
		}catch (Exception e) {
			System.out.println( e.getMessage() );
		}
		return mr;
	}
	
}
