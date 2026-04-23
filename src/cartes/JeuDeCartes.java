package cartes;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class JeuDeCartes {
	private Map<Carte, Integer> typeDeCartes = new LinkedHashMap<>();

	public JeuDeCartes() {
		// Bornes :
		typeDeCartes.put(new Borne(25), 10);
		typeDeCartes.put(new Borne(50), 10);
		typeDeCartes.put(new Borne(75), 10);
		typeDeCartes.put(new Borne(100), 12);
		typeDeCartes.put(new Borne(200), 4);

		// Parades :
		typeDeCartes.put(new Parade(Type.FEU), 14);
		typeDeCartes.put(new FinLimite(), 6);
		typeDeCartes.put(new Parade(Type.ESSENCE), 6);
		typeDeCartes.put(new Parade(Type.CREVAISON), 6);
		typeDeCartes.put(new Parade(Type.ACCIDENT), 6);

		// Attaques :
		typeDeCartes.put(new Attaque(Type.FEU), 5);
		typeDeCartes.put(new DebutLimite(), 4);
		typeDeCartes.put(new Attaque(Type.ESSENCE), 3);
		typeDeCartes.put(new Attaque(Type.CREVAISON), 3);
		typeDeCartes.put(new Attaque(Type.ACCIDENT), 3);

		// Bottes :
		typeDeCartes.put(new Botte(Type.FEU), 1);
		typeDeCartes.put(new Botte(Type.ESSENCE), 1);
		typeDeCartes.put(new Botte(Type.CREVAISON), 1);
		typeDeCartes.put(new Botte(Type.ACCIDENT), 1);
	}

	public String affichageJeuDeCartes() {
		StringBuilder result = new StringBuilder();

		for (Entry<Carte, Integer> entry : typeDeCartes.entrySet()) {
			result.append(entry.getValue()).append(" ").append(entry.getKey()).append("\n");
		}

		return result.toString();
	}

	public Carte[] donnerCartes() {
		int nbCartes = 0;
		for (Entry<Carte, Integer> entry : typeDeCartes.entrySet()) {
			nbCartes += entry.getValue();
		}

		Carte[] cartes = new Carte[nbCartes];
		int currentIdx = 0;

		for (Entry<Carte, Integer> entry : typeDeCartes.entrySet()) {
			for (int i = 0; i < entry.getValue(); i++) {
				cartes[currentIdx] = entry.getKey();
				currentIdx++;
			}
		}

		return cartes;
	}

	public boolean checkCount() {
		Carte[] cartes = donnerCartes();

		for (Entry<Carte, Integer> entry : typeDeCartes.entrySet()) {
			int nbConfiguration = entry.getValue();
			Carte carteConfiguration = entry.getKey();

			int nbExemplaires = 0;
			for (Carte carte : cartes) {
				if (carte.equals(carteConfiguration)) {
					nbExemplaires++;
				}
			}

			if (nbExemplaires != nbConfiguration) {
				return false;
			}
		}

		return true;
	}
}
