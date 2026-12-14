package matrius;

import java.util.Scanner;

public class MaximDeMatriu {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int casos = sc.nextInt();

		for (int i = 0; i < casos; i++) {

			int f = sc.nextInt();
			int c = sc.nextInt();

			int[][] mat = new int[f][c];

			omplirMatriu(mat);

			int max = Integer.MIN_VALUE;

			int fila = sc.nextInt();
			int columna = sc.nextInt();

			for (int j = 0; j < mat.length; j++) {
				for (int k = 0; k < mat[0].length; k++) {
					if (mat[j][k] > max) {
						max = mat[j][k];
						fila = j;
						columna = k;
					}
				}
			}
			fila++;
			columna++;
			System.out.println(fila + " " + columna);
		}

	}

	public static void omplirMatriu(int[][] mat) {
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[0].length; j++) {
				mat[i][j] = sc.nextInt();
			}
		}
	}
}
