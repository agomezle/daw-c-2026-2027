package matrius;

import java.util.Scanner;

public class MetodesMatrius {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int[][] mat = new int[5][5];

		omplirMatriu(mat);
		imprimirMatriu(mat);

		boolean fora = esticFora(mat, 5, 0);
		System.out.println("Està fora la posició 5, 0? " + fora);

		if (!esticFora(mat, 2, 3)) {
			System.out.println("NO estic fora");
		}

		System.out.println("Imprimir fila 2: ");
		imprimirFila(mat, 2);

		System.out.println("Imprimir fila 2 inversa: ");
		imprimirFilaInversa(mat, 2);

		System.out.println("Imprimir columna 3: ");
		imprimirColumna(mat, 3);

		System.out.println("Imprimir diagonal: ");
		imprimirDiagonal(mat);

		System.out.println("Imprimir diagonal inversa: ");
		imprimirDiagonalInversa(mat);
	}

	public static void imprimirMatriu(int[][] matriu) {
		for (int i = 0; i < matriu.length; i++) {
			for (int j = 0; j < matriu[0].length; j++) {
				System.out.print(matriu[i][j] + " ");
			}
			System.out.println();
		}
	}

	public static void omplirMatriu(int[][] mat) {
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[0].length; j++) {
				// mat[i][j] = sc.nextInt();
				mat[i][j] = i * j;
			}
		}
	}

	public static boolean esticFora(int[][] mat, int f, int c) {
		if (f < 0 || c < 0 || f > mat.length - 1 || c > mat[0].length - 1)
			return true;
		return false;
	}

	public static void imprimirFila(int[][] mat, int fila) {
		for (int i = 0; i < mat[0].length; i++) {
			System.out.print(mat[fila][i] + " ");
		}
		System.out.println();
	}

	public static void imprimirFilaInversa(int[][] mat, int fila) {
		for (int i = mat[0].length - 1; i >= 0; i--) {
			System.out.print(mat[fila][i] + " ");
		}
		System.out.println();
	}

	public static void imprimirColumna(int[][] mat, int columna) {
		for (int i = 0; i < mat.length; i++) {
			System.out.println(mat[i][columna]);
		}
	}

	public static void imprimirDiagonal(int[][] mat) {
		for (int i = 0; i < mat.length; i++) {
			System.out.println(mat[i][i]);
		}
	}

	public static void imprimirDiagonalInversa(int[][] mat) {
		for (int i = 0; i < mat.length; i++) {
			System.out.println(mat[i][mat.length - 1 - i]);
		}
	}

}
