package cursojava.executavel;

import cursojava.classes.Aluno;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		/* new Aluno() e uma instancia (criacao de objeto) */
		/* aluno1 e uma referencia para o objeto aluno */
		/* Aluno e uma variavel de referencia criado na classe (MOLDE) */
		Aluno aluno1 = new Aluno();
		aluno1.setNome("Joao");
		aluno1.setIdade(50);
		aluno1.setDataNascimento("05/10/2000");
		aluno1.setRegistroGeral("11111111");
		aluno1.setNumeroCpf("111.222.333-44");
		aluno1.setNomeMae("Maria");
		aluno1.setNomePai("jose");
		aluno1.setDataMatricula("10/02/2005");
		aluno1.setSerieMatriculado("5");
		aluno1.setNota1(90);
		aluno1.setNota2(80.8);
		aluno1.setNota3(70.9);
		aluno1.setNota4(90.7);

		System.out.println("Nome e igual: " + aluno1.getNome());
		System.out.println("Idade e igual: " + aluno1.getIdade());
		System.out.println("Data de nascimento e igual: " + aluno1.getDataNascimento());
		System.out.println("Registro geral: " + aluno1.getRegistroGeral());
		System.out.println("CPF: " + aluno1.getNumeroCpf());
		System.out.println("Nome da mae e igual: " + aluno1.getNomeMae());
		System.out.println("Nome do pai e igual: " + aluno1.getNomePai());
		System.out.println("Data Natricula: " + aluno1.getDataMatricula());
		System.out.println("Serie: " + aluno1.getSerieMatriculado());
		System.out.println("Media das notas: " + aluno1.getMediaNota());
		System.out.println("Resultado = " + (aluno1.getAlunoAprovado() ? "Aprovado" : "Reprovado"));
		System.out.println("Resultado 2 = " + aluno1.getAlunoAprovado2());

		Aluno aluno2 = new Aluno();/* Aqui sera o Pedro */

		Aluno aluno3 = new Aluno();/* Aqui sera o Rodrigho */

		Aluno aluno4 = new Aluno("Maria"); /* Objeto sempre tera por padrao o nome Maria */

		Aluno aluno5 = new Aluno("Jose", 50); /* Definindo o nome e a idade do Jose, usando o construtor definido */
	}
}
