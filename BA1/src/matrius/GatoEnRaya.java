package matrius;

import java.util.Scanner;

public class GatoEnRaya {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int n = sc.nextInt();

		for (int i = 0; i < n; i++) {
			int f = sc.nextInt();
			int c = sc.nextInt();

			int mat[][] = new int[f][c];

			omplirMatriu(mat);
			
			calcularGatoEnRaya(mat);
			
		}

	}

	private static void calcularGatoEnRaya(int[][] mat) {
		int cont = 0;
		for(int i = 0; i < mat.length; i++) {
			for(int j = 0; j < mat[0].length; j++) {
				// Comprovant columnes
				if(mat[i][j] == 1 
						&& !esticFora(mat, i-1, j) && mat[i-1][j] == 1
						&& !esticFora(mat, i+1, j) && mat[i+1][j] == 1) {
					cont++;
					mat[i][j] = 0;
					mat[i-1][j] = 0;
					mat[i+1][j] = 0;
				}
				// Comprovant files
				if(mat[i][j] == 1
						&& !esticFora(mat, i, j-1) && mat[i][j-1] == 1
						&& !esticFora(mat, i, j+1) && mat[i][j+1] ==1) {
					cont++;
					mat[i][j] = 0;
					mat[i][j-1] = 0;
					mat[i][j+1] = 0;
				}
				// Comprovant diagonals
				if(mat[i][j] == 1
						&& !esticFora(mat, i-1, j-1) && mat[i-1][j-1] == 1
						&& !esticFora(mat, i+1, j+1) && mat[i+1][j+1] == 1) {
					cont++;
					mat[i][j] = 0;
					mat[i-1][j-1] = 0;
					mat[i+1][j+1] = 0;
				}
				// Comprovant diagonals inverses
				if(mat[i][j] == 1
						&& !esticFora(mat, i+1, j-1) && mat[i+1][j-1] == 1
						&& !esticFora(mat, i-1, j+1) && mat[i-1][j+1] == 1) {
					cont++;
					mat[i][j] = 0;
					mat[i-1][j+1] = 0;
					mat[i+1][j-1] = 0;
				}
			}
		}
		System.out.println(cont);
	}

	public static void omplirMatriu(int[][] mat) {
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[0].length; j++) {
				mat[i][j] = sc.nextInt();
			}
		}
	}
	
	public static boolean esticFora(int[][] mat, int f, int c) {
		if (f < 0 || c < 0 || f > mat.length - 1 || c > mat[0].length - 1)
			return true;
		return false;
	}

}
