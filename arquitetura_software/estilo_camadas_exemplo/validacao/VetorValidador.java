package validacao;

class VetorValidador {
	
	public static void validarIgualdadeDeDimensoes( double vetorA[], double vetorB[] ) {
		if( vetorA.length != vetorB.length )
			throw new RuntimeException("O tamanho dos vetores não coincide!");
	}
	
}
