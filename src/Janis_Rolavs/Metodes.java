package Janis_Rolavs;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Metodes {
	public static Scanner scan = new Scanner(System.in);

	static String kontuPieslegsanas(String[] konti, String[] paroles) {
		String vards, parole;
		do {
		vards = JOptionPane.showInputDialog(null, "Lietotājvārds: ", "Jautājums", JOptionPane.QUESTION_MESSAGE);
		}while(vards == null);
		for(int i=0; i<konti.length; i++) {
			if(konti[i].matches(vards)) {
				do {
				parole = JOptionPane.showInputDialog(null, "Ievadi paroli: ", "Jautājums", JOptionPane.QUESTION_MESSAGE);
				}while(parole == null);
				if(parole.matches(paroles[i])) {
					JOptionPane.showMessageDialog(null, "Veiksmīgi pieslēgts kontā!", "Ziņojums", JOptionPane.INFORMATION_MESSAGE);
					System.out.println(konti[i]);
					return konti[i];
				}else if(parole != paroles[paroles.length-1]) {
					return "Nepareiza parole";
				}
			}else if(vards != konti[konti.length-1]) {
			return "Konts nav atrasts!";
			}
			}
		return "Konts nav atrasts!";
			
		}
	}
