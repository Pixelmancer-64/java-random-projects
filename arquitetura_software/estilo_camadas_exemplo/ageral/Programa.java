package ageral;

import api.MatematicaAPI;

public class Programa {
	
	public static void main(String[] args) {
		
		MatematicaAPI mapi = new MatematicaAPI();
		double v1[] = {1.8, 2.9, 3.0};
		double v2[] = {1.0, 2.0, 3.0};
		double v3[] = mapi.somarVetores(v1, v2);
		System.out.println( v3[2] );
		
	}
	
}
