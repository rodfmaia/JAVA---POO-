package cursojava.executavel;

import javax.swing.JOptionPane;

public class PrimeiraClasseJava {

	/* Main e um metodo auto executavel em java */
	public static void main(String[] args) {

		String carros = JOptionPane.showInputDialog("Informe a quantidade de carros");
		String pessoas = JOptionPane.showInputDialog("Informe a quantidade de pessoas");
		
		double carroNumero = Double.parseDouble(carros);
		double pessoasNumero = Double.parseDouble(pessoas);
		
		int divisao = (int) (carroNumero / pessoasNumero);
		
		int resto = (int) (carroNumero % pessoasNumero);
		
		int resposta = JOptionPane.showConfirmDialog(null, "Deseja ver o resultado da divisao?");
		if(resposta == 0) {
			JOptionPane.showMessageDialog(null, "Divisao para as pessoas deu: " + divisao);
		}else {
			JOptionPane.showMessageDialog(null, "Nao quis ver o resultado");
		}
		resposta = JOptionPane.showConfirmDialog(null, "Deseja ver o resto da divisao?");
		if(resposta == 0) {
			JOptionPane.showMessageDialog(null, "Resto de Divisao para as pessoas deu: " + resto);
		}else {
			JOptionPane.showMessageDialog(null, "Nao quis ver o resultado");
		}
	}
}
