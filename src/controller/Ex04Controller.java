package controller;

public class Ex04Controller {

	public Ex04Controller() {
		// TODO Auto-generated constructor stub
		super();
	}
	public String converteBinario(int n) {
		//as condições de parada retorna 0 se n = 0, já que o binário de 0 decimal é 0
		// e retorna 1 se n = 1, já que o binário de 1 decimal é 1 
		if(n == 0) {
			return "0";
		}
		if(n == 1) {
			return "1";
		}
		// o passo recursivo retorna sempre o número/2 e concatena com o resto da sua divisão por 2
		// que será  0 ou 1, armazenando-o de trás para frente e retornando no fim o n° binário
		else {			
			return converteBinario(n/2) + n%2;
		}
	}

}
