package cursojava.executavel;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		/* Estrutura de repeticao FOR com CONTINUE (continuar) */

		for (int num = 0; num <= 10; num++) { /*posso declarar a variavel dentro dos parenteses (), logo em seguida definir a quantidade de repeticoes e colocar o incremento*/
			System.out.println(num);
			if (num == 7 || num == 3 || num == 6) {
				System.out.println("OPA!! encontrei o numero " + num);
				continue;
			}
			System.out.println("PROCESSANDO LACO DE REPETICAO");
		}
	}
}
