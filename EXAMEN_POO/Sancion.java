package EXAMEN_POO;

public class Sancion {
	public static final double DIA_RETRASO=1.5;
	
	public static double calcularImporte(int diasRetraso) {
		if(diasRetraso<=0) {
			return 0;
		}
		return DIA_RETRASO*diasRetraso;
	}

}
