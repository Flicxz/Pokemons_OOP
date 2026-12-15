package Janis_Rolavs;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import javax.swing.JOptionPane;

public class Metodes {
	public static Scanner scan = new Scanner(System.in);
	public static Object[] Pokemoni = new Object [100];
	public static int pIndekss = -1;
	private static String aktivaisTreneris = null;

	public static void saglabatFaila(String fails) {
	    if (fails == null || fails.isBlank()) {
	        return;
	    }

	    try (BufferedWriter raksta = new BufferedWriter(new FileWriter(fails))) {
	        if (Pokedatnis.tVards != null && !Pokedatnis.tVards.isBlank()) {
	            raksta.write("TRENERIS|" + Pokedatnis.tVards);
	            raksta.newLine();
	        }

	        for (int i = 0; i <= Pokedatnis.pIndekss; i++) {
	            Object obj = Pokedatnis.Pokemoni[i];

	            if (obj instanceof ElektriskaisP p) {
	                raksta.write("POKEMONS|" + p.noteiktElementu() + "|" + p.noteiktName() + "|" +
	                        p.noteiktPower() + "|" + p.noteiktlevel() + "|" + p.noteiktHP() + "|" + p.noteiktMaxHP());
	                raksta.newLine();
	            } else if (obj instanceof UdensP p) {
	                raksta.write("POKEMONS|" + p.noteiktElementu() + "|" + p.noteiktName() + "|" +
	                        p.noteiktPower() + "|" + p.noteiktlevel() + "|" + p.noteiktHP() + "|" + p.noteiktMaxHP());
	                raksta.newLine();
	            } else if (obj instanceof UgunsP p) {
	                raksta.write("POKEMONS|" + p.noteiktElementu() + "|" + p.noteiktName() + "|" +
	                        p.noteiktPower() + "|" + p.noteiktlevel() + "|" + p.noteiktHP() + "|" + p.noteiktMaxHP());
	                raksta.newLine();
	            }
	        }
	    } catch (IOException e) {
	        JOptionPane.showMessageDialog(null, "Kļūda saglabājot failu: " + e.getMessage());
	    }
	}

	public static void ieladetNoFaila(String fails) {
	    if (fails == null || fails.isBlank()) {
	        return;
	    }

	    File f = new File(fails);
	    Pokedatnis.pIndekss = -1;

	    if (!f.exists()) {
	        return;
	    }

	    try (BufferedReader lasa = new BufferedReader(new FileReader(f))) {
	        String rinda;
	        while ((rinda = lasa.readLine()) != null) {
	            if (rinda.trim().isEmpty()) continue;

	            String[] r = rinda.split("\\|");
	            if (r[0].equals("TRENERIS") && r.length >= 2) {
	                Pokedatnis.tVards = r[1];
	            } else if (r[0].equals("POKEMONS") && r.length >= 7 && Pokedatnis.pIndekss < 99) {
	                Pokedatnis.pIndekss++;
	                String element = r[1];
	                String name = r[2];
	                int power = Integer.parseInt(r[3]);
	                int level = Integer.parseInt(r[4]);
	                int hp = Integer.parseInt(r[5]);
	                int maxHp = Integer.parseInt(r[6]);

	                if (element.equalsIgnoreCase("electric")) {
	                    Pokedatnis.Pokemoni[Pokedatnis.pIndekss] = new ElektriskaisP(element, name, power, level, hp, maxHp);
	                } else if (element.equalsIgnoreCase("water")) {
	                    Pokedatnis.Pokemoni[Pokedatnis.pIndekss] = new UdensP(element, name, power, level, hp, maxHp);
	                } else if (element.equalsIgnoreCase("fire")) {
	                    Pokedatnis.Pokemoni[Pokedatnis.pIndekss] = new UgunsP(element, name, power, level, hp, maxHp);
	                }
	            }
	        }
	    } catch (IOException | NumberFormatException e) {
	        JOptionPane.showMessageDialog(null, "Kļūda lasot " + fails + ": " + e.getMessage(), "Kļūda", JOptionPane.ERROR_MESSAGE);
	    }
	}

}
