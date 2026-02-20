package cartes;

public class JeuDeCartes {
	private Configuration[] typeDeCartes = new Configuration[] {
		// Bornes :
		new Configuration(new Borne(25),  10),
	    new Configuration(new Borne(50),  10),
	    new Configuration(new Borne(75),  10),
	    new Configuration(new Borne(100), 12),
	    new Configuration(new Borne(200), 4),

	    // Parades :
	    new Configuration(new Parade(Type.FEU),       14),
	    new Configuration(new FinLimite(), 			  6),
	    new Configuration(new Parade(Type.ESSENCE),   6),
	    new Configuration(new Parade(Type.CREVAISON), 6),
	    new Configuration(new Parade(Type.ACCIDENT),  6),

	    // Attaques :
	    new Configuration(new Attaque(Type.FEU),       5),
	    new Configuration(new DebutLimite(),           4),
	    new Configuration(new Attaque(Type.ESSENCE),   3),
	    new Configuration(new Attaque(Type.CREVAISON), 3),
	    new Configuration(new Attaque(Type.ACCIDENT),  3),

	    // Bottes :
	    new Configuration(new Botte(Type.FEU),       1),
	    new Configuration(new Botte(Type.ESSENCE),   1),
	    new Configuration(new Botte(Type.CREVAISON), 1),
	    new Configuration(new Botte(Type.ACCIDENT),  1)
	};

	private static class Configuration {
		private int nbExemplaires;
		private Carte carte;

		private Configuration(Carte carte, int nbExemplaires) {
			this.carte = carte;
			this.nbExemplaires = nbExemplaires;
		}

		public int getNbExemplaires() {
			return nbExemplaires;
		}

		public Carte getCarte() {
			return carte;
		}
	}

	public String affichageJeuDeCartes() {
		StringBuilder result = new StringBuilder();
		for (Configuration configuration : typeDeCartes) {
			result.append(configuration.getNbExemplaires() + " " + configuration.getCarte() + "\n");
		}
		return result.toString();
	}

	public Carte[] donnerCartes() {
		// Récupération du nombre de cartes :
		int nbCartes = 0;
		for (Configuration configuration : typeDeCartes) {
			nbCartes += configuration.getNbExemplaires();
		}

		// Création du jeu de cartes :
		Carte[] cartes = new Carte[nbCartes];
		int currentIdx = 0;

		for (Configuration configuration : typeDeCartes) {
			int nbExemplaires = configuration.getNbExemplaires();
			Carte carteActuelle = configuration.getCarte();

			for (int i = 0; i < nbExemplaires; i++) {
				cartes[currentIdx] = carteActuelle;
				currentIdx++;
			}
		}

		// Rendre les cartes :
		return cartes;
	}
}
