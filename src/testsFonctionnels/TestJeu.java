package testsFonctionnels;

import jeu.Jeu;
import jeu.Joueur;
import jeu.ZoneDeJeu;

public class TestJeu {
	public static void main(String[] args) { // Ne décommentes qu'un seul appel à la fois !
		// testTP4Partie4Question3();
		testTP4Partie4Question6();
	}

	private static void testTP4Partie4Question3() {
		Jeu jeu = new Jeu();
		Joueur jack = new Joueur("Jack", new ZoneDeJeu());
		Joueur bill = new Joueur("Bill", new ZoneDeJeu());
		Joueur luffy = new Joueur("Luffy", new ZoneDeJeu());

		jeu.inscrire(jack, bill, luffy);
		jeu.distribuerCartes();

		System.out.println(jeu.jouerTour(jack));
		System.out.println(jeu.jouerTour(bill));
		System.out.println(jeu.jouerTour(luffy));
	}

	private static void testTP4Partie4Question6() {
		Jeu jeu = new Jeu();
		Joueur jack = new Joueur("Jack", new ZoneDeJeu());
		Joueur bill = new Joueur("Bill", new ZoneDeJeu());
		Joueur luffy = new Joueur("Luffy", new ZoneDeJeu());

		jeu.inscrire(jack, bill, luffy);
		jeu.distribuerCartes();
	
		System.out.println(jeu.lancer());
	}
}