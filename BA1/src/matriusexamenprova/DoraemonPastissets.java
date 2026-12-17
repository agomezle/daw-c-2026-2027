package matriusexamenprova;

import java.util.Scanner;

public class DoraemonPastissets {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int n = sc.nextInt();
		int m = sc.nextInt();

		int[][] mat = new int[n][m];

		omplirMatriu(mat);

		int posFila = sc.nextInt();
		int posColumna = sc.nextInt();

		// AMUNT
		int amunt = 0;
		for (int i = 0; i < posFila; i++) {
			amunt = amunt + mat[i][posColumna];
		}

		// AVALL
		int avall = 0;
		for (int i = posFila + 1; i < n; i++) {
			avall = avall + mat[i][posColumna];
		}

		// ESQUERRA
		int esquerra = 0;
		for (int j = 0; j < posColumna; j++) {
			esquerra = esquerra + mat[posFila][j];
		}

		// DRETA
		int dreta = 0;
		for (int j = posColumna + 1; j < m; j++) {
			dreta = dreta + mat[posFila][j];
		}
		
		/* També podeu recórrer d'altres formes les direccions per fer menys bucles,
		 * depèn com ho feu, recorder que necessitareu comprovar
		 * que no us sortiu (funció esticFora()) */
		
		int maxim = mat[posFila][posColumna]; // Posició inicial
		String sortida = "NO SORTIR"; // Si la posició inicial ens dona més punts, no sortim

		if (amunt > maxim) {
			maxim = amunt;
			sortida = "AMUNT";
		}
		if (avall > maxim) {
			maxim = avall;
			sortida = "AVALL";
		}
		if (esquerra > maxim) {
			maxim = esquerra;
			sortida = "ESQUERRA";
		}
		if (dreta > maxim) {
			maxim = dreta;
			sortida = "DRETA";
		}

		System.out.println(sortida);
	}

	public static void omplirMatriu(int[][] mat) {
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[0].length; j++) {
				mat[i][j] = sc.nextInt();
			}
		}
	}
}