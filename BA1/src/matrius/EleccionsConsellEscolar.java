package matrius;

import java.util.Scanner;

public class EleccionsConsellEscolar {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int num = sc.nextInt();

		String[][] mat = new String[num][num];

		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[0].length; j++) {
				mat[i][j] = ".";
			}
		}

		for (int i = 0; i < mat.length; i++) {
			mat[i][i] = "X";
			mat[i][mat.length - 1 - i] = "X";

		}
		for (int i = 0; i < mat.length; i++) {
			mat[num - 1][i] = "X";
			mat[0][i] = "X";

		}
		for (int i = 0; i < mat.length; i++) {
			mat[i][num - 1] = "X";
			mat[i][0] = "X";

		}
		imprimirMatriu(mat);

	}

	public static void imprimirMatriu(String[][] matriu) {
		for (int i = 0; i < matriu.length; i++) {
			for (int j = 0; j < matriu[0].length; j++) {
				System.out.print(matriu[i][j] + " ");
			}
			System.out.println();
		}
	}
}
