package jeu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import cartes.Carte;
import cartes.JeuDeCartes;
import utils.GestionCartes;

public class Jeu {
	private Sabot sabot;
	private static final int NBCARTES = 6;
	private Set<Joueur> joueurs = new LinkedHashSet<>();
		// Si mon moi du futur se demande où je l'ai trouvé, c'était en fouillant ici : https://en.wikipedia.org/wiki/Java_collections_framework
		// Demander à Madame Chaudet si ce choix est intéressant !
	private Iterator<Joueur> iterateurJoueurs;

	public Jeu() {
		JeuDeCartes jeuDeCartes = new JeuDeCartes();
		List<Carte> listeCartes = new ArrayList<>();

		// Mélange des cartes :
		Collections.addAll(listeCartes, jeuDeCartes.donnerCartes());
		listeCartes = GestionCartes.melanger(listeCartes);

		// Création du sabot :
		this.sabot = new Sabot(listeCartes.toArray(new Carte[0]));
	}

	public void inscrire(Joueur... joueurs) {
		for (Joueur joueur : joueurs) {
			this.joueurs.add(joueur);
		}
	}

	public void distribuerCartes() {
		for (int i = 0; i < NBCARTES; i++) {
			for (Joueur joueur : joueurs) {
				joueur.prendreCarte(sabot);
			}
		}
	}

	public String jouerTour(Joueur joueur) { // On préfère aligner les ".append" plutôt que de les faire à la suite pour la lisibilité. Il faut aussi les aligner dans les autres méthodes !
		StringBuilder resultat = new StringBuilder();

		Carte cartePiochee = joueur.prendreCarte(sabot);
		resultat.append("Le joueur ");
		resultat.append(joueur);
		resultat.append(" a pioche ");
		resultat.append(cartePiochee);
		resultat.append("\n");
		resultat.append("Il a dans sa main : ");
		resultat.append(joueur.getMainJoueur());
		resultat.append("\n");

		Coup coup = joueur.choisirCoup(joueurs);
		joueur.retirerDeLaMain(coup.getCarte());

		if (coup.getCible() == null) {
			sabot.ajouterCarte(coup.getCarte());
		} else {
			coup.getCible().deposer(coup.getCarte());
		}

		resultat.append(joueur);
		resultat.append(" ");
		resultat.append(coup);

		return resultat.toString();
	}

	public Joueur donnerJoueurSuivant() {
		if (iterateurJoueurs == null || !iterateurJoueurs.hasNext()) {
			iterateurJoueurs = joueurs.iterator();
		}

		return iterateurJoueurs.next();
	}

	public String lancer() {
		StringBuilder resultat = new StringBuilder();

		while (!sabot.estVide()) {
			Joueur joueur = donnerJoueurSuivant();
			resultat.append(jouerTour(joueur)).append("\n");

			if (joueur.donnerKmParcourus() >= 1000) {
				resultat.append("Le joueur ").append(joueur).append(" a gagné !");
				return resultat.toString();
			}
		}

		List<Joueur> classement = classement();
		resultat.append("Classement final : ").append(classement).append("\n");
		if (!classement.isEmpty()) {
			resultat.append("Le vainqueur est ").append(classement.get(0)).append(" !");
		}

		return resultat.toString();
	}

	public List<Joueur> classement() {
		Set<Joueur> joueursClasses = new TreeSet<>(
			new Comparator<>() { // Comparator<> et Comparator<Joueur> fonctionnent car le compilateur peut "inférer le type" à partir du contexte, donc on peut se passer de <Joueur> ici.
				@Override
				public int compare(Joueur joueur1, Joueur joueur2) {
					int differenceKmParcourus = joueur1.donnerKmParcourus() - joueur2.donnerKmParcourus();
					if (differenceKmParcourus != 0) {
						return differenceKmParcourus;
					}
					return joueur1.getNom().compareTo(joueur2.getNom());
				}
			}
		);

		joueursClasses.addAll(joueurs);
		return new ArrayList<>(joueursClasses);
	}
}
