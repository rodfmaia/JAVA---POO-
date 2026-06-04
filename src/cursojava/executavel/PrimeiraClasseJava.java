package cursojava.executavel;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		int nota1 = 90;
		int nota2 = 90;
		int nota3 = 90;
		int nota4 = 90;
		int media = 0;

		media = (nota1 + nota2 + nota3 + nota4) / 4;

		/*Operacoes logicas aninhadas: sao operacoes dentro de operacoes*/
		
		if(media >= 50) {
			if(media >= 70) {
				if(media >=90) {
				System.out.println("Aluno aprovado direto - Parabens: " + media);
				}else {
					System.out.println("Aluno aprovado direto: " + media);
				}
			}else {
				System.out.println("Aluno em Recuperacao: " + media);
			}
		}else {
			System.out.println("Aluno Reprovado direto: " + media);
		}
	}
}
