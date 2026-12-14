package matrius;

import java.util.Scanner;

public class SumaFilesIColumnes {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int f = sc.nextInt();
		int c = sc.nextInt();

		int[][] mat = new int[f][c];

		omplirMatriu(mat);

		int k = sc.nextInt();

		int acumulador = 0;
		for (int i = 0; i < mat.length; i++) {

			acumulador += mat[i][k];

		}
		
		int acumulador2 = 0;
		for (int i = 0; i < mat[0].length; i++) {

			acumulador2 += mat[k][i];

		}
		System.out.println(acumulador2 + "  " + acumulador);

	}

	public static void omplirMatriu(int[][] mat) {
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[0].length; j++) {
				mat[i][j] = sc.nextInt();
			}
		}
	}
}
