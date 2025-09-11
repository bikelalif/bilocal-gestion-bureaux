package fr.ensiie.gelo.bilocal.util;

import java.io.Serializable;
import java.util.Comparator;

/**
 * Cette classe définit un ordre total sur les intervalles de dates.
 */
public class ComparateurIntervalleDates implements Comparator<IntervalleDates>, Serializable {
	/**
	 * numéro de version pour la sérialisation.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * compare deux intervalles de dates selon la date de début des intervalles,
	 * puis, en cas d'égalité, selon la longueur, c'est-à-dire la date de fin des
	 * intervalles.
	 * 
	 * @param intervalle1 premier intervalle de dates.
	 * @param intervalle2 second intervalle de dates.
	 * @return un entier négatif, zéro, ou un entier positif selon que que le
	 *         premier objet est « inférieur », « égal », ou « supérieur » au second
	 *         objet.
	 */
	@Override
	public int compare(final IntervalleDates intervalle1, final IntervalleDates intervalle2) {
		if (intervalle1 == null) {
			throw new IllegalArgumentException("le premier intervalle ne peut pas être null");
		}
		if (intervalle2 == null) {
			throw new IllegalArgumentException("le second intervalle ne peut pas être null");
		}
		int comparateurDateDebut = intervalle1.getDateDebut().compareTo(intervalle2.getDateDebut());
		int comparateurDateFin = intervalle1.getDateFin().compareTo(intervalle2.getDateFin());
		if (comparateurDateDebut == 0) {
			return ((comparateurDateFin == 0) ? comparateurDateDebut : comparateurDateFin);
		} else {
			return comparateurDateDebut;
		}
	}
}
