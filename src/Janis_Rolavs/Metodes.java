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
	
	public static void apskatitFailu(String fails) {
	    if (fails == null || fails.isBlank()) {
	        return;
	    }

	    File f = new File(fails);
	    if (!f.exists()) {
	        JOptionPane.showMessageDialog(null, "Fails " + fails + " vēl nav izveidots!", "Informācija", JOptionPane.INFORMATION_MESSAGE);
	        return;
	    }

	    StringBuilder saturs = new StringBuilder();
	    try (BufferedReader lasa = new BufferedReader(new FileReader(f))) {
	        String rinda;
	        while ((rinda = lasa.readLine()) != null) {
	            saturs.append(rinda).append("\n");
	        }
	    } catch (IOException e) {
	        JOptionPane.showMessageDialog(null, "Kļūda lasot " + fails + ": " + e.getMessage(), "Kļūda", JOptionPane.ERROR_MESSAGE);
	        return;
	    }

	    if (saturs.length() == 0) {
	        saturs.append("Fails ir tukšs");
	    }

	    JOptionPane.showMessageDialog(null, saturs.toString(), "Informācija", JOptionPane.INFORMATION_MESSAGE);
	}

	public static void saglabatieTreneri() {
	    if (Pokedatnis.tVards == null || Pokedatnis.tVards.isBlank()) {
	        JOptionPane.showMessageDialog(null, "Nav saglabātu treneru!");
	        return;
	    }

	    StringBuilder sb = new StringBuilder("Treneri:\n");
	    sb.append("[0] ").append(Pokedatnis.tVards).append(" — Pokemoni: ");
	    if (Pokedatnis.pIndekss < 0) {
	        sb.append("nav");
	    } else {
	        for (int i = 0; i <= Pokedatnis.pIndekss; i++) {
	            if (Pokedatnis.Pokemoni[i] instanceof ElektriskaisP p) {
	                sb.append(p.noteiktName());
	            } else if (Pokedatnis.Pokemoni[i] instanceof UdensP p) {
	                sb.append(p.noteiktName());
	            } else if (Pokedatnis.Pokemoni[i] instanceof UgunsP p) {
	                sb.append(p.noteiktName());
	            } else {
	                sb.append(Pokedatnis.Pokemoni[i]);
	            }
	            if (i < Pokedatnis.pIndekss) sb.append(", ");
	        }
	    }

	    sb.append("\nIevadi trenera indeksu, lai ieietu profilā:");
	    String ievade = JOptionPane.showInputDialog(null, sb.toString(), "Treneri", JOptionPane.QUESTION_MESSAGE);
	    if (ievade == null || ievade.trim().isEmpty()) return;

	    try {
	        int idx = Integer.parseInt(ievade.trim());
	        if (idx == 0) {
	            StringBuilder profils = new StringBuilder("Trenera profils: " + Pokedatnis.tVards + "\nPokemoni:\n");
	            for (int i = 0; i <= Pokedatnis.pIndekss; i++) {
	                if (Pokedatnis.Pokemoni[i] instanceof ElektriskaisP p) {
	                    profils.append(i).append(". ").append(p.noteiktName()).append(" (").append(p.noteiktElementu()).append(", HP: ").append(p.noteiktHP()).append("/").append(p.noteiktMaxHP()).append(", Lvl: ").append(p.noteiktlevel()).append(")\n");
	                } else if (Pokedatnis.Pokemoni[i] instanceof UdensP p) {
	                    profils.append(i).append(". ").append(p.noteiktName()).append(" (").append(p.noteiktElementu()).append(", HP: ").append(p.noteiktHP()).append("/").append(p.noteiktMaxHP()).append(", Lvl: ").append(p.noteiktlevel()).append(")\n");
	                } else if (Pokedatnis.Pokemoni[i] instanceof UgunsP p) {
	                    profils.append(i).append(". ").append(p.noteiktName()).append(" (").append(p.noteiktElementu()).append(", HP: ").append(p.noteiktHP()).append("/").append(p.noteiktMaxHP()).append(", Lvl: ").append(p.noteiktlevel()).append(")\n");
	                }
	            }
	            JOptionPane.showMessageDialog(null, profils.toString(), "Informācija", JOptionPane.INFORMATION_MESSAGE);
	        } else {
	            JOptionPane.showMessageDialog(null, "Nepareizs trenera indekss!");
	        }
	    } catch (NumberFormatException e) {
	        JOptionPane.showMessageDialog(null, "Lūdzu, ievadi skaitli!");
	    }
	}


	public static void saglabatFaila(String fails) {
	    if (fails == null || fails.isBlank()) {
	        return;
	    }

	    try (BufferedWriter raksta = new BufferedWriter(new FileWriter(fails))) {
	        if (Pokedatnis.tVards != null && !Pokedatnis.tVards.isBlank()) {
	            raksta.write("Treneris|" + Pokedatnis.tVards);
	            raksta.newLine();
	        }

	        for (int i = 0; i <= Pokedatnis.pIndekss; i++) {

	            if (Pokedatnis.Pokemoni[i] instanceof ElektriskaisP p) {
	                raksta.write("Pokemons|" + p.noteiktElementu() + "|" + p.noteiktName() + "|" +
	                        p.noteiktPower() + "|" + p.noteiktlevel() + "|" + p.noteiktHP() + "|" + p.noteiktMaxHP());
	                raksta.newLine();
	            } else if (Pokedatnis.Pokemoni[i] instanceof UdensP p) {
	                raksta.write("Pokemons|" + p.noteiktElementu() + "|" + p.noteiktName() + "|" +
	                        p.noteiktPower() + "|" + p.noteiktlevel() + "|" + p.noteiktHP() + "|" + p.noteiktMaxHP());
	                raksta.newLine();
	            } else if (Pokedatnis.Pokemoni[i] instanceof UgunsP p) {
	                raksta.write("Pokemons|" + p.noteiktElementu() + "|" + p.noteiktName() + "|" +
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
	            if (r[0].equals("Treneris") && r.length >= 2) {
	                Pokedatnis.tVards = r[1];
	            } else if (r[0].equals("Pokemons") && r.length >= 7 && Pokedatnis.pIndekss < 99) {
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
