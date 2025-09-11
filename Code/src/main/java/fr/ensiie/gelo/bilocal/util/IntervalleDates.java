package fr.ensiie.gelo.bilocal.util;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Classe représentant un intervalle de dates. La date de début est avant la
 * date de fin ; la date de début peut être {@link LocalDate#MIN} ; la date de
 * fin peut être {@link LocalDate#MAX}.
 */
public final class IntervalleDates {
	/**
	 * la date du début de l'intervalle.
	 */
	private final LocalDate dateDebut;
	/**
	 * la date de fin de l'intervalle.
	 */
	private final LocalDate dateFin;

	/**
	 * @param dateDebut la date de début.
	 * @param dateFin la date de fin.
	 * 
	 * construit un intervalle.
	 */
	public IntervalleDates(final LocalDate dateDebut, final LocalDate dateFin) {
		if (dateDebut == null) {
			throw new IllegalArgumentException("la date de début ne peut pas être null");
		}
		if (dateFin == null) {
			throw new IllegalArgumentException("la date de fin ne peut pas être null");
		}
		if (dateFin.isAfter(dateFin)) {
			throw new IllegalArgumentException("la date de début doit être avant la date de fin");
		}
		this.dateDebut = dateDebut;
		this.dateFin = dateFin;
	}

	/**
	 * obtient la date de début de l'intervalle.
	 * 
	 * @return la date de début.
	 */
	public LocalDate getDateDebut() {
		return dateDebut;
	}

	/**
	 * obtient la date de fin de l'intervalle.
	 * 
	 * @return la date de fin.
	 */
	public LocalDate getDateFin() {
		return dateFin;
	}

	/**
	 * retourne vrai si la date proposée est dans cet intervalle, les bornes étant
	 * incluses.
	 * 
	 * @param dateATester la date à tester.
	 * @param intervalle  l'intervalle de référence.
	 * @return vrai si dans cet intervalle.
	 */
	public static boolean dateEstDansIntervalleDates(final LocalDate dateATester, final IntervalleDates intervalle) {
		if (dateATester == null || intervalle == null) {
			return false;
		} else {
			return dateATester.isEqual(intervalle.dateDebut)
					|| (dateATester.isAfter(intervalle.dateDebut) && dateATester.isBefore(intervalle.dateFin))
					|| dateATester.isEqual(intervalle.dateFin);
		}
	}

	/**
	 * retourne vrai si les deux intervalles proposées s'intersectent, les bornes
	 * étant incluses dans l'intersection.
	 * 
	 * @param intervalle1 le premier intervalle.
	 * @param intervalle2 le second intervalle.
	 * @return vrai si les deux intervalles s'intersectent.
	 */
	public static boolean intervallesDatesSIntersectent(final IntervalleDates intervalle1,
			final IntervalleDates intervalle2) {
		if (intervalle1 == null || intervalle2 == null) {
			return false;
		} else {
			return dateEstDansIntervalleDates(intervalle1.dateDebut, intervalle2)
					|| dateEstDansIntervalleDates(intervalle1.dateFin, intervalle2);
		}
	}

	@Override
	public int hashCode() {
		return Objects.hash(dateDebut, dateFin);
	}

	@Override
	public boolean equals(final Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof IntervalleDates)) {
			return false;
		}
		IntervalleDates other = (IntervalleDates) obj;
		return Objects.equals(dateDebut, other.dateDebut) && Objects.equals(dateFin, other.dateFin);
	}

	@Override
	public String toString() {
		return "IntervalleDates [dateDebut=" + dateDebut + ", dateFin=" + dateFin + "]";
	}
}
