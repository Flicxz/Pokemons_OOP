package Janis_Rolavs;


import javax.swing.JOptionPane;

public class Pokedatnis {
public String konti[] = new String [100];

	public static void main(String[] args) {
		String izvelne;
		String[] darbibas = {"Kontu izveide", 
				"Login", "Apturēt"};
		
		do {
			izvelne = (String)JOptionPane.showInputDialog(null, 
			"Izvēlies darbību", "Izvēle", JOptionPane.QUESTION_MESSAGE,
			null, darbibas, darbibas[0]);
			
			
			switch(izvelne) {
			case "Kontu izveide": 
				Metodes.kontuIzveide();
				break;
				
			case "Login":
				Metodes.kontuPieslegsanas();
				break;
				
				
				

	}
		}while(izvelne != "Apturēt");
	}

}
