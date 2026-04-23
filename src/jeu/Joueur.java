package jeu;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import cartes.Botte;
import cartes.Carte;

public class Joueur {
	private String nom;
	private ZoneDeJeu zoneDeJeu;
	private MainJoueur mainJoueur = new MainJoueur();
	private static final Random RANDOM = new Random();

	public Joueur(String nom, ZoneDeJeu zoneDeJeu) {
		this.nom = nom;
		this.zoneDeJeu = zoneDeJeu;
	}

	public String getNom() {
		return nom;
	}

	public MainJoueur getMainJoueur() {
		return mainJoueur;
	}

	@Override
	public String toString() {
		return nom;
	}

	@Override
	public boolean equals(Object object) {
		if (object instanceof Joueur joueur) {
			return nom.equals(joueur.getNom());
		}
		return false;
	}

	@Override
	public int hashCode() {
		return 67 * nom.hashCode();
	}

	public void donner(Carte carte) {
		mainJoueur.prendre(carte);
	}

	public Carte prendreCarte(Sabot sabot) {
		if (sabot.estVide()) {
			return null;
		}

		Carte premiereCarte = sabot.piocher();
		donner(premiereCarte);

		return premiereCarte;
	}

	public int donnerKmParcourus() {
		return zoneDeJeu.donnerKmParcourus();
	}

	public void deposer(Carte carte) {
		zoneDeJeu.deposer(carte);
	}

	public boolean estDepotAutorise(Carte carte) {
		return zoneDeJeu.estDepotAutorise(carte);
	}

	public Set<Coup> coupsPossibles(Set<Joueur> participants) {
		Set<Coup> coups = new HashSet<>();

		for (Joueur participant : participants) {
			for (Carte carte : mainJoueur) {
				Coup coup = new Coup(this, carte, participant);
				if (coup.estValide()) {
					coups.add(coup);
				}
			}
		}

		return coups;
	}

	public Set<Coup> coupsDefausse() {
		Set<Coup> coups = new HashSet<>();

		for (Carte carte : mainJoueur) {
			coups.add(new Coup(this, carte, null));
		}

		return coups;
	}

	public void retirerDeLaMain(Carte carte) {
		mainJoueur.jouer(carte);
	}

	private Coup choisirCoupAleatoire(Set<Coup> coups) {
		ArrayList<Coup> listeCoups = new ArrayList<>(coups);
		return listeCoups.get(RANDOM.nextInt(listeCoups.size()));
	}

	public Coup choisirCoup(Set<Joueur> participants) {
		Set<Coup> coups = coupsPossibles(participants);

		if (!coups.isEmpty()) {
			return choisirCoupAleatoire(coups);
		}

		return choisirCoupAleatoire(coupsDefausse());
	}

	public Set<Botte> donnerBottes() {
		return zoneDeJeu.donnerBottes();
	}

	public Carte donnerSommetPile() {
		return zoneDeJeu.donnerSommetPile();
	}

	public boolean aLimitationVitesse() {
		return zoneDeJeu.aLimitationVitesse();
	}

	public String afficherEtatJoueur() {
		return "bottes : " + donnerBottes() + "\n"
				+ "limitation de vitesse : " + aLimitationVitesse() + "\n"
				+ "sommet pile de bataille : " + donnerSommetPile() + "\n"
				+ "main : " + mainJoueur;
	}
}
