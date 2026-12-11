package matrius;

import java.util.Scanner;

public class EstimadaMatriu {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Declarar matriu

		int[][] mat = new int[3][4]; // Mida i mida

		// Nombre de files
		System.out.println("Files: " + mat.length);

		// Nombre de columnes
		System.out.println("Columnes: " + mat[0].length);

		// Omplir matriu
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[0].length; j++) {
				mat[i][j] = j;
			}
		}

		// Imprimir matriu
		/*
		 * for (int i = 0; i < mat.length; i++) { for (int j = 0; j < mat[0].length;
		 * j++) { System.out.print(mat[i][j]+" "); } System.out.println(); }
		 */

		imprimirMatriu(mat);
		System.out.println();
		imprimirMatriu(mat);
		
		sc.close();
	}

	public static void imprimirMatriu(int[][] matriu) {
		for (int i = 0; i < matriu.length; i++) {
			for (int j = 0; j < matriu[0].length; j++) {
				System.out.print(matriu[i][j] + " ");
			}
			System.out.println();
		}
	}

}
