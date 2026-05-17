package matrizNumerosJava;

public class ClasseMetodos {
	
	public int [][] somarMatrizes(int[][] m1, int[][] m2) {
		int resultado [][]= new int[2][2];
		
		for(int x = 0; x < 2; x++) {
			for(int y = 0; y < 2; y++) {
				resultado[x][y] = m1[x][y] + m2[x][y]; 
			}
		}
		return resultado;
	}
	
	
	public String gerarTextoMatriz(int[][] matriz) {
		String texto = "";
		
		for(int x = 0; x < 2; x++) {
			for(int y = 0; y < 2; y++) {
				texto = texto + matriz[x][y] + "    ";

	
			}
			texto = texto + "\n\n";
		}
		return texto;
		
	}
	
	
}

		




