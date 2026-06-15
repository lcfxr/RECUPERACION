package _ACT1_08;

public class Main {

	public static void main(String[] args) {
		BateriaPatinete bp = new BateriaPatinete();
		
		bp.setPorcentajeCarga(40);
		bp.cargar(30);
		bp.usar(50);
		bp.usar(50);
		
		System.out.println("Porcentaje final de carga: " +bp.getPorcentajeCarga());

	}

}
