package matrius;

import java.util.Scanner;

public class Alfil {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int casos = sc.nextInt();
		sc.nextLine(); // EL BUG

		for (int i = 0; i < casos; i++) {
			
			String[] pos = sc.nextLine().split(""); // separem lletra a lletra
			
			/* CONVERTIR POSICIONS A POSICIONS DE MATRIU */
			
			int fila = 0;
			
			switch(pos[0]) { // Lletra (p. ex: "e")
			case "a":
				fila = 0;
				break;
			case "b":
				fila = 1;
				break;
			case "c":
				fila = 2;
				break;
			case "d":
				fila = 3;
				break;
			case "e":
				fila = 4;
				break;
			case "f":
				fila = 5;
				break;
			case "g":
				fila = 6;
				break;
			case "h":
				fila = 7;
				break;
			}
			
			int columna = Integer.parseInt(pos[1]) - 1;
			
			/* COMPTAR CASELLES */
			
			int caselles = 0;
			int[][] taulell = new int[8][8];
			
			for(int j = 1; j < 8; j++) {				
				if(!esticFora(taulell, fila+j, columna+j)) {
					caselles++;
				}
				if(!esticFora(taulell, fila+j, columna-j)) {
					caselles++;
				}
				if(!esticFora(taulell, fila-j, columna-j)) {
					caselles++;
				}
				if(!esticFora(taulell, fila-j, columna+j)) {
					caselles++;
				}
			}
			
			System.out.println(caselles);
		}

	}
	

	public static boolean esticFora(int[][] mat, int f, int c) {
		if (f < 0 || c < 0 || f > mat.length - 1 || c > mat[0].length - 1)
			return true;
		return false;
	}

}
