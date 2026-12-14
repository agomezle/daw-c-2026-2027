package matrius;

import java.util.Scanner;

public class SumaMatrius {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int as = sc.nextInt();
		int[][] matri1 = new int [as][as];
		int[][] matri2 = new int [as][as];
		omplirMatriu(matri1);
		omplirMatriu(matri2);
		for (int i = 0; i < matri1.length; i++) {
			for (int j = 0; j < matri1[0].length; j++) {
				matri1[i][j] += matri2[i][j];
			}
		}
		imprimirMatriu(matri1);
		
		
		
	}
	public static void omplirMatriu(int[][] mat) {
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[0].length; j++) {
				mat[i][j] = sc.nextInt();
			}
		}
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
