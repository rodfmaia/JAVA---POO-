package cursojava.executavel;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;


import cursojava.classes.Aluno;
import cursojava.classes.Disciplina;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {
		List<Aluno> alunos = new ArrayList<Aluno>();
		
		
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
		
		for (int pos = 0; pos < alunos.size(); pos++) {
			
			Aluno aluno = alunos.get(pos);
			
			if(aluno.getNome().equalsIgnoreCase("eu")) {
				Aluno trocar = new Aluno();
				trocar.setNome("Aluno foi trocado");
				
				Disciplina disciplina = new Disciplina();
				disciplina.setDisciplina("Matematica");
				disciplina.setNota(96);
				
				trocar.getDisciplinas().add(disciplina);
				
				alunos.set(pos, trocar);
				aluno = alunos.get(pos);
			}
			
			System.out.println("-------------------------------------------------");
			System.out.println("Aluno = " + aluno.getNome());
			System.out.println("Média do aluno = " + aluno.getMediaNota());
			System.out.println("Resultado = " + aluno.getAlunoAprovado2());
			System.out.println("-------------------------------------------------");
			
			for (int posd = 0; posd < aluno.getDisciplinas().size(); posd ++) {
				Disciplina disc = aluno.getDisciplinas().get(posd);
				System.out.println(" Materia = " + disc.getDisciplina() + " Nota = " + disc.getNota());
				
			}
		}
		
		

	
	}
}
