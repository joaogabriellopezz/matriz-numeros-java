package matrizNumerosJava;

import javax.swing.JOptionPane;



public class ClassePrincipal {

	public static void main(String[] args) {
		
		int[][] matrizA = new int[2][2];
		int[][] matrizB = new int[2][2];
		
		ClasseMetodos metodos = new ClasseMetodos();
		
		
		for (int x = 0; x < 2; x++) {
			for (int y = 0; y < 2; y++) {
				String texto = JOptionPane.showInputDialog("Matriz A - Digite o valor da Linha " + x + " Coluna " + y + ": ");
				matrizA[x][y] = Integer.parseInt(texto); 
				
			}
		
		
		}
		
		
		
		for (int x = 0; x < 2; x++) {
			for (int y = 0; y < 2; y++) {
				String texto = JOptionPane.showInputDialog("Matriz B - Digite o valor da Linha " + x + " Coluna " + y + ": ");
				matrizB[x][y] = Integer.parseInt(texto); 
			}
		}
		
		
		int[][] matrizResultado = metodos.somarMatrizes(matrizA, matrizB);
		
		String textoA = metodos.gerarTextoMatriz(matrizA);
		String textoB = metodos.gerarTextoMatriz(matrizB);
		String textoSoma = metodos.gerarTextoMatriz(matrizResultado);
			
		String mensagemFinal = "===== M A T R I Z E S   D I G I T A D A S =====\n\n" +
                "Matriz A:\n" + textoA + "\n" +
                "Matriz B:\n" + textoB + "\n" +
                "Resultado da soma:\n" + textoSoma;
		
		JOptionPane.showMessageDialog(null, mensagemFinal);
	}

		
		
		
	}


