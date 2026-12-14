package matrius;

import java.util.*;

public class Notes1 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int casos = sc.nextInt();

		for (int i = 0; i < casos; i++) {
			int fila = sc.nextInt();
			int columna = sc.nextInt();
			int[][] mat = new int[fila][columna];
			omplirMatriu(mat);
			
			for (int j = 0; j< mat.length; j++) {
				int suma = 0;
				
				for (int k = 0; k < mat[0].length; k++) {
					suma += mat[j][k];
				}
				System.out.print(suma/columna + " ");
			}
			System.out.println();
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
