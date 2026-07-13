package cursojava.executavel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.swing.JOptionPane;


import cursojava.classes.Aluno;
import cursojava.classes.Disciplina;
import cursojava.constantes.StatusAluno;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {
		
		
		String login = JOptionPane.showInputDialog("Informe o login");
		String senha = JOptionPane.showInputDialog("Informe a senha");
		
		if(login.equalsIgnoreCase("Admin") && senha.equalsIgnoreCase("Admin123")) {
			
		
		
		
		
		List<Aluno> alunos = new ArrayList<Aluno>();
		
		HashMap<String, List<Aluno>> maps = new HashMap<String, List<Aluno>>();
		
		for (int qtd = 1 ; qtd <= 2; qtd ++) {
			
		
		/* new Aluno() e uma instancia (criacao de objeto) */
		/* aluno1 e uma referencia para o objeto aluno */

		String nome = JOptionPane.showInputDialog("Qual o nome do aluno"+ qtd + " ?");/*
		String idade = JOptionPane.showInputDialog("Qual a idade?");
		String dataNascimento = JOptionPane.showInputDialog("Data de Nascimento:");
		String rg = JOptionPane.showInputDialog("RG: ");
		String cpf = JOptionPane.showInputDialog("CPF: ");
		String nomemae = JOptionPane.showInputDialog("Nome da mae: ");
		String nomepai = JOptionPane.showInputDialog("Nome do pai: ");
		String dataMatricula = JOptionPane.showInputDialog("data da matricula: ");
		String seriematriculado = JOptionPane.showInputDialog("Serie do aluno: ");
		String nomeescola = JOptionPane.showInputDialog("Qual é o nome da escola?");*/

		Aluno aluno1 = new Aluno();
		aluno1.setNome(nome);/*
		aluno1.setIdade(Integer.valueOf(idade));
		aluno1.setDataNascimento(dataNascimento);
		aluno1.setRegistroGeral(rg);
		aluno1.setNumeroCpf(cpf);
		aluno1.setNomeMae(nomemae);
		aluno1.setNomePai(nomepai);
		aluno1.setDataMatricula(dataMatricula);
		aluno1.setSerieMatriculado(seriematriculado);
		aluno1.setNomeEscola(nomeescola);*/

		for (int pos = 1; pos <= 1; pos++) {
			String nomeDisciplina = JOptionPane.showInputDialog("Nome da disciplina" + pos + " ?");
			String notaDisciplina = JOptionPane.showInputDialog("Nota da disciplina" + pos + " ?");

			Disciplina disciplina = new Disciplina();
			disciplina.setDisciplina(nomeDisciplina);
			disciplina.setNota(Double.valueOf(notaDisciplina));
			aluno1.getDisciplinas().add(disciplina);
		}
		
		int escolha = JOptionPane.showConfirmDialog(null, "Deseja Remover alguma Disciplina? ");

		if (escolha == 0) {

			int continuarRemover = 0;
			
			while (continuarRemover == 0) {
				String disciplinaRemover = JOptionPane.showInputDialog("Qual a disciplina 1, 2, 3 ou 4");
				aluno1.getDisciplinas().remove(Integer.valueOf(disciplinaRemover).intValue() - 1);
				continuarRemover = JOptionPane.showConfirmDialog(null, "Continuar a remover?");
			}
		}
		
		alunos.add(aluno1);
		
		}
		
		maps.put(StatusAluno.APROVADO, new ArrayList<Aluno>());
		maps.put(StatusAluno.REPROVADO, new ArrayList<Aluno>());
		maps.put(StatusAluno.RECUPERACAO, new ArrayList<Aluno>());
		
		for (Aluno aluno : alunos) {
			
			if(aluno.getAlunoAprovado2().equalsIgnoreCase(StatusAluno.APROVADO)) {
				maps.get(StatusAluno.APROVADO).add(aluno);
			}else
				if(aluno.getAlunoAprovado2().equalsIgnoreCase(StatusAluno.RECUPERACAO)) {
					maps.get(StatusAluno.RECUPERACAO).add(aluno);
				}else  if (aluno.getAlunoAprovado2().equalsIgnoreCase(StatusAluno.REPROVADO)){
					maps.get(StatusAluno.REPROVADO).add(aluno);
				}
			
		}
		System.out.println("----------------------------- Lista dos Aprovados ----------------------------------------");
		System.out.println("Lista dos Aprovados");
		for (Aluno aluno : maps.get(StatusAluno.APROVADO)) {
			System.out.println(aluno.getNome() + " Resultado = " + aluno.getAlunoAprovado2() + " com Media = " + aluno.getMediaNota());
		
		}
		System.out.println("----------------------------- Lista dos Em Recuperacao ----------------------------------------");
		System.out.println("Lista dos em Recuperacao");
		for (Aluno aluno : maps.get(StatusAluno.RECUPERACAO)) {
			System.out.println(aluno.getNome() + " Resultado = " + aluno.getAlunoAprovado2() + " com Media = " + aluno.getMediaNota());
		
		}
		System.out.println("----------------------------- Lista dos Reprovados ----------------------------------------");
		System.out.println("Lista dos Reprovados");
		for (Aluno aluno : maps.get(StatusAluno.REPROVADO)) {
			System.out.println(aluno.getNome() + " Resultado = " + aluno.getAlunoAprovado2() + " com Media = " + aluno.getMediaNota());
		
			}
		
		}
	}
}