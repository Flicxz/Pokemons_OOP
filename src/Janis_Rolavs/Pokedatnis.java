package Janis_Rolavs;


import java.io.IOException;
import java.net.MalformedURLException;
import java.util.Scanner;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.JOptionPane;

public class Pokedatnis {
    public static Scanner scan = new Scanner(System.in);
    public static Object[] Pokemoni = new Object[100];
    public static int pIndekss = -1;
    public static String fails = "treneri.txt";
    public static String tVards = null;

    public static void izveletiesP() {
        String izv;
        String[] elements = {"Electric", "Water", "Fire"};
        String[] pokemoni = new String[5];
        izv = (String) JOptionPane.showInputDialog(null,
                "Izvēlies elementu", "Izvēle", JOptionPane.QUESTION_MESSAGE,
                null, elements, elements[0]);

        if (izv == null) 
        	return;

        String element, name;
        int power = 20, level = 1, HP = 100, maxHP = 100;

        switch (izv) {
            case "Electric":
                if (pIndekss >= 99) {
                    JOptionPane.showMessageDialog(null, "Pokemonu limits sasniegts!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                pIndekss++;
                element = "electric";
                pokemoni = new String[]{"Pikachu", "Jolteon", "Zapdos", "Luxray", "Magnezone"};
                izv = (String) JOptionPane.showInputDialog(null,
                        "Izvēlies pokemonu", "Izvēle", JOptionPane.QUESTION_MESSAGE,
                        null, pokemoni, pokemoni[0]);
                name = izv;
                Pokemoni[pIndekss] = new ElektriskaisP(element, name, power, level, HP, maxHP);
                Metodes.saglabatFaila(fails);
                JOptionPane.showMessageDialog(null, "Jūs izvēlējāties " + name + ", kuram elements ir " + element);
                break;

            case "Water":
                if (pIndekss >= 99) {
                    JOptionPane.showMessageDialog(null, "Pokemonu limits sasniegts!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                pIndekss++;
                element = "water";
                pokemoni = new String[]{"Squirtle", "Gyarados", "Vaporeon", "Blastoise", "Greninja"};
                izv = (String) JOptionPane.showInputDialog(null,
                        "Izvēlies pokemonu", "Izvēle", JOptionPane.QUESTION_MESSAGE,
                        null, pokemoni, pokemoni[0]);
                name = izv;
                Pokemoni[pIndekss] = new UdensP(element, name, power, level, HP, maxHP);
                Metodes.saglabatFaila(fails);
                JOptionPane.showMessageDialog(null, "Jūs izvēlējāties " + name + ", kuram elements ir " + element);
                break;

            case "Fire":
                if (pIndekss >= 99) {
                    JOptionPane.showMessageDialog(null, "Pokemonu limits sasniegts!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                pIndekss++;
                element = "fire";
                pokemoni = new String[]{"Charmander", "Charizard", "Arcanine", "Flareon", "Blaziken"};
                izv = (String) JOptionPane.showInputDialog(null,
                        "Izvēlies pokemonu", "Izvēle", JOptionPane.QUESTION_MESSAGE,
                        null, pokemoni, pokemoni[0]);
                name = izv;
                Pokemoni[pIndekss] = new UgunsP(element, name, power, level, HP, maxHP);
                Metodes.saglabatFaila(fails);
                JOptionPane.showMessageDialog(null, "Jūs izvēlējāties " + name + ", kuram elements ir " + element);
                break;
        }
    }

    public static void main(String[] args) throws MalformedURLException,
            UnsupportedAudioFileException, IOException, LineUnavailableException {
        Metodes.ieladetNoFaila(fails);
        String izvelne;
        String[] darbibas = {"Ievadīt trenera vārdu", "Izvēlēties pokemonu", "Treneri", "Apskatīt trenerus un pokemonus", "Apturēt"};

        do {
            izvelne = (String) JOptionPane.showInputDialog(null,
                    "Izvēlies darbību", "Izvēle", JOptionPane.QUESTION_MESSAGE,
                    null, darbibas, darbibas[0]);

            if (izvelne == null) 
            	break;

            switch (izvelne) {
            
            	case "Ievadīt trenera vārdu":
            		do {
            		tVards = JOptionPane.showInputDialog(null, "Kā sauks treneri?");
            		}while(tVards == null || tVards.trim().isEmpty());
            		break;
            		
                case "Izvēlēties pokemonu":
                    izveletiesP();
                    break;
                    
                case "Treneri":
                    Metodes.saglabatieTreneri();
                    break;

                case "Apskatīt trenerus un pokemonus":
                    Metodes.apskatitFailu(fails);
                    break;
                	
            }
        } while (!izvelne.equals("Apturēt"));
    }
}