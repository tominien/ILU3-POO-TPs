package utils;

import java.util.Random;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.ListIterator;

public class GestionCartes { // Pourquoi la classe en elle-même n'est pas statique ?
	private static Random random = new Random();

	private GestionCartes() throws IllegalStateException {
		throw new IllegalStateException();
	}

	public static <T> T extraireOld(List<T> liste) {
		int index = random.nextInt(liste.size());
		return liste.remove(index);
	}

	// TODO: Utiliser le constructeur du List Iterator -> Pas de boucle
	public static <T> T extraire(List<T> liste) {
		int index = random.nextInt(liste.size());

		// On initialise un itérateur directement à l'indice choisi :
		ListIterator<T> iterator = liste.listIterator(index);

		// Supprimer l'élément de la liste :
		T element = iterator.next();
		iterator.remove();

		return element;
	}

	public static <T> List<T> melanger(List<T> liste) {
		List<T> listeMelangee = new ArrayList<>();

		while (!liste.isEmpty()) {
			T carte = extraire(liste);
			listeMelangee.add(carte);
		}

		return listeMelangee;
	}

	public static <T> boolean verifierMelange(List<T> liste1, List<T> liste2) {
		if (liste1.size() != liste2.size()) {
			return false;
		}

		for (T element : liste1) {
			if (Collections.frequency(liste1, element) != Collections.frequency(liste2, element)) {
				return false;
			}
		}

		return true;
	}

	public static <T> List<T> rassembler(List<T> liste) {
		List<T> consecutifs = new ArrayList<>();

	    for (T element : liste) {
	    	int dernierIndex = consecutifs.lastIndexOf(element);

	    	if (dernierIndex != -1) {
	    		consecutifs.add(dernierIndex, element);
	    	} else {
	    		consecutifs.add(element);
	    	}
	    }

		return consecutifs;
	}

	private static <T> boolean sublistContains(List<T> liste, T element, int startIndex) {
		for (ListIterator<T> iterator = liste.listIterator(startIndex); iterator.hasNext();) {
			T currentElement = iterator.next();

			if (currentElement.equals(element)) {
				return true;
			}
		}

		return false;
	}

	public static <T> boolean verifierRassemblement(List<T> liste) {
		T previousElement = null;

		for (ListIterator<T> iterator = liste.listIterator(); iterator.hasNext();) {
			T newElement = iterator.next();

			if (!newElement.equals(previousElement) && sublistContains(liste, previousElement, iterator.nextIndex())) {
				return false;
			}

			previousElement = newElement;
		}

		return true;
	}
}
