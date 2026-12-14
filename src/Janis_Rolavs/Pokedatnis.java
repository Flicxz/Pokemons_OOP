package Janis_Rolavs;


import java.util.Scanner;

import javax.swing.JOptionPane;

public class Pokedatnis {
public static String konti[] = new String [100];
public static String paroles[] = new String [konti.length];
public static Scanner scan = new Scanner(System.in);

public static void izveletiesP() {
	String[] elements = {"Electric", "Water", "Fire"};
}

	public static void main(String[] args) {
		boolean login = false;
		String izvelne, parole, vards;
		String[] darbibas = {"Kontu izveide", 
				"Login", "Izvēlēties pokemonu", "Apturēt"};
		
		do {
			izvelne = (String)JOptionPane.showInputDialog(null, 
			"Izvēlies darbību", "Izvēle", JOptionPane.QUESTION_MESSAGE,
			null, darbibas, darbibas[0]);
			
			
			switch(izvelne) {
			case "Kontu izveide": 
				vards = JOptionPane.showInputDialog(null, "Lietotājvārds: ", "Jautājums", JOptionPane.QUESTION_MESSAGE);
				if(vards == null || vards.isBlank())
					break;
				for(int i = 0; i<konti.length; i++) {
					if(konti[i] == null) {
						konti[i] = vards;
						System.out.println(konti[i]);
						break;
					}else if(konti[i] == vards) {
						JOptionPane.showMessageDialog(null, "Lietotājvārds ir aizņemts!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
						break;
					}
				}
				do {
				parole = JOptionPane.showInputDialog(null, "Ievadi paroli:", "Jautājums", JOptionPane.QUESTION_MESSAGE);
				}while(parole == null || parole.isBlank());
				for(int i = 0; i<paroles.length; i++) {
					if(paroles[i] == null) {
					paroles[i] = parole;
					System.out.println(paroles[i]);
					JOptionPane.showMessageDialog(null, "Konts veiksmīgi uztaisīts!");
					break;
					}
				}
				break;
				
			case "Login":
				if(Metodes.kontuPieslegsanas(konti, paroles) == "Konts nav atrasts!") {
				JOptionPane.showMessageDialog(null, "Konts nav atrasts!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
				break;
				}else
				login = true;
				
			case "Izvēlēties pokemonu":
				if(login == false) {
					JOptionPane.showMessageDialog(null, "Sākumā pieslēdzies kontā!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
					break;
				}else	
				izveletiesP();
				

	}
		}while(izvelne != "Apturēt");
	}

}
