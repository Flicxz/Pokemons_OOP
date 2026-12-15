package Janis_Rolavs;


import java.io.IOException;
import java.net.MalformedURLException;
import java.util.Scanner;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.JOptionPane;

public class Pokedatnis {
public static Scanner scan = new Scanner(System.in);



public static void izveletiesP() {
	String izv;
	String[] elements = {"Electric", "Water", "Fire"};
	String[] pokemoni = new String [5];
	Object[] Pokemoni = new Object [100];
	izv = (String)JOptionPane.showInputDialog(null, 
			"Izvēlies elementu", "Izvēle", JOptionPane.QUESTION_MESSAGE,
			null, elements, elements[0]);
	String element, name;
	int power = 20, level = 1, HP = 100, maxHP = 100;
	int pIndekss = -1;
	 switch (izv) {
     case "Electric":
    	 if(pIndekss > 100)
     		JOptionPane.showMessageDialog(null, "Pokemonu limits sasniegts!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
    	 
    	 pIndekss++;
    	 element = "electric";
         pokemoni = new String[]{"Pikachu", "Jolteon", "Zapdos", "Luxray", "Magnezone"};
         izv = (String)JOptionPane.showInputDialog(null, 
     			"Izvēlies pokemonu", "Izvēle", JOptionPane.QUESTION_MESSAGE,
     			null, pokemoni, pokemoni[0]);
         name = izv;
         Pokemoni[pIndekss] = new ElektriskaisP(element, name, power, level, HP, maxHP);
         JOptionPane.showMessageDialog(null, "Jūs izvēlējāties " + name + ", kuram elements ir " + element);
         break;
     case "Water":
    	 if(pIndekss > 100)
     		JOptionPane.showMessageDialog(null, "Pokemonu limits sasniegts!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
    	 
    	 pIndekss++;
    	 element = "water";
         pokemoni = new String[]{"Squirtle", "Gyarados", "Vaporeon", "Blastoise", "Greninja"};
         izv = (String)JOptionPane.showInputDialog(null, 
      			"Izvēlies pokemonu", "Izvēle", JOptionPane.QUESTION_MESSAGE,
      			null, pokemoni, pokemoni[0]);
         name = izv;
         Pokemoni[pIndekss] = new UdensP(element, name, power, level, HP, maxHP);
         JOptionPane.showMessageDialog(null, "Jūs izvēlējāties " + name + ", kuram elements ir " + element);
         break;
     case "Fire":
    	 if(pIndekss > 100)
    		JOptionPane.showMessageDialog(null, "Pokemonu limits sasniegts!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
    		 
    	 pIndekss++;
    	 element = "fire";
         pokemoni = new String[]{"Charmander", "Charizard", "Arcanine", "Flareon", "Blaziken"};
         izv = (String)JOptionPane.showInputDialog(null, 
      			"Izvēlies pokemonu", "Izvēle", JOptionPane.QUESTION_MESSAGE,
      			null, pokemoni, pokemoni[0]);
         name = izv;
         Pokemoni[pIndekss] = new UgunsP(element, name, power, level, HP, maxHP);
         JOptionPane.showMessageDialog(null, "Jūs izvēlējāties " + name + ", kuram elements ir " + element);
         break;
 }
}

	public static void main(String[] args)  throws MalformedURLException,
	UnsupportedAudioFileException, IOException, LineUnavailableException{
		String izvelne;
		String[] darbibas = {"Izvēlēties pokemonu", "Apturēt"};
		
		do {
			izvelne = (String)JOptionPane.showInputDialog(null, 
			"Izvēlies darbību", "Izvēle", JOptionPane.QUESTION_MESSAGE,
			null, darbibas, darbibas[0]);
			
			
			switch(izvelne) {
			case "Izvēlēties pokemonu":
				izveletiesP();
				break;
	}
		}while(izvelne != "Apturēt");
	}

}

