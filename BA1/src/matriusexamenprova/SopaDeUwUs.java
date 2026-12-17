package matriusexamenprova;

import java.util.Scanner;

public class SopaDeUwUs {

	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		int n = sc.nextInt();
		int m = sc.nextInt();
		
		String[][] mat = new String[n][m];
		
		omplirMatriu(mat);
		
		int fil = sc.nextInt();
		int col = sc.nextInt();
		
		int uwu = 0;
		
		for (int i = 0; i < mat.length - 2; i++) {
			if(mat[i][col] == "u" 
					&& mat[i+1][col] == "w"
					&& mat[i+2][col] == "u")
				uwu++;
		}
		
		for (int i = 0; i < mat[0].length - 2; i++) {
			if(mat[fil][i] == "u" 
					&& mat[fil][i+1] == "w"
					&& mat[fil][i+2] == "u")
				uwu++;
		}
		
		if(uwu >= 2)
			System.out.println("UWU");
		else if (uwu == 1)
			System.out.println("uwu");
		else
			System.out.println("uwun't");
	}
	
	public static void omplirMatriu(String[][] mat) {
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[0].length; j++) {
				mat[i][j] = sc.next();
			}
		}
	}

}
