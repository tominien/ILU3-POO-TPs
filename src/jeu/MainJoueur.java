package jeu;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;

import cartes.Carte;

public class MainJoueur implements Iterable<Carte> {
	private List<Carte> listeCartes = new LinkedList<>();

	@Override
	public String toString() {
		return listeCartes.toString();
	}

	public void prendre(Carte carte) {
		listeCartes.add(carte);
	}

	public void jouer(Carte carte) {
		assert listeCartes.contains(carte);

		listeCartes.remove(carte);
	}

	@Override
	public Iterator<Carte> iterator() {
		return new Iterateur();
	}

	private class Iterateur implements Iterator<Carte> {
		private int indiceIterateur = 0;

		@Override
		public boolean hasNext() {
			return indiceIterateur < listeCartes.size();
		}

		@Override
		public Carte next() {
			if (hasNext()) {
				return listeCartes.get(indiceIterateur++);
			} else {
				throw new NoSuchElementException();
			}
		}
	}
}
