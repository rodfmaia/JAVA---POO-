package cursojava.executavel;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		int nota1 = 90;
		int nota2 = 60;
		int nota3 = 70;
		int nota4 = 80;
		int media = 0;

		media = (nota1 + nota2 + nota3 + nota4) / 4;

		/*Condicoes logicas com if e else*/
		/*
		if (media >= 70) {
			System.out.println("Aluno foi aprovado: " + media);
		} else if (media >= 40 && media <= 69) {
			System.out.println("Aluno em recuperacao: " + media);
		} else {
			System.out.println("aluno reprovado: " + media);
		}*/

			/*Operadores ternarios sao para micro validacoes*/
		
		String saidaResultado;
		
		saidaResultado = media >= 70 ? "Aluno aprovado" : (media >= 40 && media <= 69) ? "Aluno em Recuperacao" : "Reprovado" ;
		System.out.println(saidaResultado); 
	}
}
