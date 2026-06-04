package cursojava.executavel;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		int mediaAluno = 50;
		String nome = "Rod";

		if (mediaAluno >= 70 && nome.equals("Rod")) {
			System.out.println("Parabens vc esta aprovado");
		} else if (mediaAluno < 70) {
			System.out.println("Voce esta Reprovado");
		} else {
			System.out.println("Aluno nao encontrado!");
		}
	}
}
