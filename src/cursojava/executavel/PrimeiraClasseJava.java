package cursojava.executavel;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		/* Estrutura de repeticao while */

		int numero = 0;
		int numero2 = 0;

		while (numero <= 10) { /* Verifica e depois executa o codigo */
			System.out.println("O numero atual e: " + numero);
			numero++; /*Precisa colocar o incremento na variavel para que ele nao caia em loop infinito*/
		}

		/*------------------------------------*/

		do { /* Primeiro executa e depois verifica */
			System.out.println("O numero atual e: " + numero2);
			numero2++; /*Precisa colocar o incremento na variavel para que ele nao caia em loop infinito*/
		} while (numero2 <= 10);
	}
}
