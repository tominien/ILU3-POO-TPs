package jeu;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

import cartes.Attaque;
import cartes.Bataille;
import cartes.Limite;
import cartes.Parade;
import cartes.Type;
import cartes.Borne;
import cartes.Botte;
import cartes.Carte;
import cartes.Cartes;
import cartes.DebutLimite;
import cartes.FinLimite;

public class ZoneDeJeu {
	private LinkedList<Limite> pileLimitesVitesses = new LinkedList<>();
	private LinkedList<Bataille> bataille = new LinkedList<>();
	private LinkedList<Borne> bornes = new LinkedList<>();
	private Set<Botte> bottes = new HashSet<>();

	public int donnerLimitationVitesse() {
		if (estPrioritaire()) {
			return 200;
		}
		if (pileLimitesVitesses.isEmpty() || pileLimitesVitesses.getLast() instanceof FinLimite) {
			return 200;
		}
		return 50;
	}

	public int donnerKmParcourus() {
		int somme = 0;

		for (Borne borne : bornes) {
			somme += borne.getKm();
		}

		return somme;
	}

	public void deposer(Carte carte) {
		if (carte instanceof Borne borne) {
			bornes.add(borne);
		} else if (carte instanceof Limite limite) {
			pileLimitesVitesses.add(limite);
		} else if (carte instanceof Botte botte) {
			bottes.add(botte);
		} else if (carte instanceof Bataille carteBataille) {
			bataille.add(carteBataille);
		}
	}

	public boolean peutAvancer() {
		if (bataille.isEmpty()) {
			return estPrioritaire();
		}

		Bataille sommet = bataille.getLast();

		if (sommet.equals(Cartes.FEU_VERT)) {
			return true;
		}

		if (sommet instanceof Parade) {
			return estPrioritaire();
		}

		if (sommet instanceof Attaque attaque) {
			if (attaque.getType() == Type.FEU) {
				return estPrioritaire();
			}
			return bottes.contains(new Botte(attaque.getType()));
		}

		return false;
	}

	private boolean estDepotFeuVertAutorise() {
		if (estPrioritaire()) {
			return false;
		}

		if (bataille.isEmpty()) {
			return true;
		}

		Bataille sommet = bataille.getLast();

		return sommet.equals(Cartes.FEU_ROUGE)
				|| (sommet instanceof Parade && !sommet.equals(Cartes.FEU_VERT))
				|| (sommet instanceof Attaque && bottes.contains(new Botte(sommet.getType())));
	}

	private boolean estDepotBorneAutorise(Borne borne) {
		return peutAvancer() && borne.getKm() <= donnerLimitationVitesse() && donnerKmParcourus() + borne.getKm() <= 1000;
	}

	private boolean estDepotLimiteAutorise(Limite limite) {
		if (estPrioritaire()) {
			return false;
		}

		if (limite instanceof DebutLimite) {
			return pileLimitesVitesses.isEmpty() || pileLimitesVitesses.getLast() instanceof FinLimite;
		}

		return !pileLimitesVitesses.isEmpty() && pileLimitesVitesses.getLast() instanceof DebutLimite;
	}

	private boolean estDepotBatailleAutorise(Bataille carteBataille) {
		if (bottes.contains(new Botte(carteBataille.getType()))) {
			return false;
		}

		if (carteBataille instanceof Attaque) {
			return peutAvancer();
		}

		if (carteBataille.equals(Cartes.FEU_VERT)) {
			return estDepotFeuVertAutorise();
		}

		return !bataille.isEmpty()
				&& bataille.getLast() instanceof Attaque attaque
				&& attaque.getType() == carteBataille.getType();
	}

	public boolean estDepotAutorise(Carte carte) {
		if (carte instanceof Botte) {
			return true;
		}

		if (carte instanceof Borne borne) {
			return estDepotBorneAutorise(borne);
		}

		if (carte instanceof Limite limite) {
			return estDepotLimiteAutorise(limite);
		}

		if (carte instanceof Bataille carteBataille) {
			return estDepotBatailleAutorise(carteBataille);
		}

		return false;
	}

	public boolean estPrioritaire() {
		return bottes.contains(Cartes.PRIORITAIRE);
	}

	public Set<Botte> donnerBottes() {
		return bottes;
	}

	public Carte donnerSommetPile() {
		if (bataille.isEmpty()) {
			return null;
		}
		return bataille.getLast();
	}

	public boolean aLimitationVitesse() {
		return donnerLimitationVitesse() == 50;
	}
}
