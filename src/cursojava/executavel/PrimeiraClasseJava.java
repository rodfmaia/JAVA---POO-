package cursojava.executavel;

import javax.swing.JOptionPane;

import cursojava.classes.Aluno;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		/* new Aluno() e uma instancia (criacao de objeto) */
		/* aluno1 e uma referencia para o objeto aluno */
		/* Aluno e uma variavel de referencia criado na classe (MOLDE) */
		
		String nome = JOptionPane.showInputDialog("Qual o nome do aluno?");
		String idade = JOptionPane.showInputDialog("Qual a idade?");
		String dataNascimento = JOptionPane.showInputDialog("Data de Nascimento:");
		String rg = JOptionPane.showInputDialog("RG: ");
		String cpf = JOptionPane.showInputDialog("CPF: ");
		String nomemae = JOptionPane.showInputDialog("Nome da mae: ");
		String nomepai = JOptionPane.showInputDialog("Nome do pai: ");
		String dataMatricula = JOptionPane.showInputDialog("data da matricula: ");
		String seriematriculado = JOptionPane.showInputDialog("Serie do aluno: ");
		String nota1 = JOptionPane.showInputDialog("Qual e a primeira nota do aluno?");
		String nota2 = JOptionPane.showInputDialog("Qual e a segunda nota do aluno?");
		String nota3 = JOptionPane.showInputDialog("Qual e a terceira nota do aluno?");
		String nota4 = JOptionPane.showInputDialog("Qual e a quarta nota do aluno?");
		
		Aluno aluno1 = new Aluno();
		aluno1.setNome(nome);
		aluno1.setIdade(Integer.valueOf(idade));
		aluno1.setDataNascimento(dataNascimento);
		aluno1.setRegistroGeral(rg);
		aluno1.setNumeroCpf(cpf);
		aluno1.setNomeMae(nomemae);
		aluno1.setNomePai(nomepai);
		aluno1.setDataMatricula(dataMatricula);
		aluno1.setSerieMatriculado(seriematriculado);
		aluno1.setNota1(Double.parseDouble(nota1));
		aluno1.setNota2(Double.parseDouble(nota2));
		aluno1.setNota3(Double.parseDouble(nota3));
		aluno1.setNota4(Double.parseDouble(nota4));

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
