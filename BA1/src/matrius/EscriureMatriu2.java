package matrius;

import java.util.Scanner;

public class EscriureMatriu2 {
	
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		
		int f = sc.nextInt();
		int c = sc.nextInt();
		
		int[][] mat = new int[f][c];
		
		omplirMatriu(mat);
		
		int x = sc.nextInt();
		int y = sc.nextInt();
		
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[0].length; j++) {
				if (mat[i][j] == x) {
					mat[i][j] = y;
				}
			}
		}
		
		imprimirMatriu(mat);
		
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
