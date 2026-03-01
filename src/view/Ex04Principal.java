package view;
import controller.Ex04Controller;
import javax.swing.*;

public class Ex04Principal {

	public static void main(String[] args) {
		// TODO Auto-generated constructor stub
		int n = -1;
		while(n<0 || n>2000) {
			n = Integer.parseInt(JOptionPane.showInputDialog("Digite o número:"));
		}
		Ex04Controller ex = new Ex04Controller();
		System.out.println(n+" em binário é "+ex.converteBinario(n));
	}

}
