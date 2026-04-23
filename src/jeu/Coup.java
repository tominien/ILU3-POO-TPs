package jeu;

import cartes.Attaque;
import cartes.Carte;
import cartes.Limite;

public class Coup {
	private Joueur joueurCourant;
	private Carte carte;
	private Joueur cible;

	public Coup(Joueur joueurCourant, Carte carte, Joueur cible) {
		this.joueurCourant = joueurCourant;
		this.carte = carte;
		this.cible = cible;
	}

	public Joueur getJoueurCourant() {
		return joueurCourant;
	}

	public Carte getCarte() {
		return carte;
	}

	public Joueur getCible() {
		return cible;
	}

	public boolean estValide() {
		if (cible == null || !cible.estDepotAutorise(carte)) {
			return false;
		}

		if (carte instanceof Attaque || carte instanceof Limite) {
			return !joueurCourant.equals(cible);
		}

		return joueurCourant.equals(cible);
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Coup coup) {
			return joueurCourant.equals(coup.joueurCourant)
					&& carte.equals(coup.carte)
					&& ((cible == null && coup.cible == null)
							|| (cible != null && cible.equals(coup.cible)));
		}
		return false;
	}

	@Override
	public int hashCode() {
		int resultat = 17;
		resultat = 31 * resultat + joueurCourant.hashCode();
		resultat = 31 * resultat + carte.hashCode();
		resultat = 31 * resultat + (cible == null ? 0 : cible.hashCode());
		return resultat;
	}

	@Override
	public String toString() {
		if (cible == null) {
			return "defausse la carte " + carte;
		}

		if (joueurCourant.equals(cible)) {
			return "depose la carte " + carte + " dans sa zone de jeu";
		}

		return "depose la carte " + carte + " dans la zone de jeu de " + cible;
	}
}
