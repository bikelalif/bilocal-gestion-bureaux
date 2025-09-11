package fr.ensiie.gelo.bilocal.util;

import java.time.LocalDate;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class ExempleManipulationsIntervalleDates {

	public static void main(String[] args) {
		try {
			new IntervalleDates(null, Datutil.aujourdhui());
		} catch (IllegalArgumentException e) {
			// nop
		}
		try {
			new IntervalleDates(Datutil.aujourdhui(), null);
		} catch (IllegalArgumentException e) {
			// nop
		}
		try {
			new IntervalleDates(null, null);
		} catch (IllegalArgumentException e) {
			// nop
		}
		try {
			new IntervalleDates(Datutil.ajouterJoursADate(Datutil.aujourdhui(), 1), Datutil.aujourdhui());
		} catch (IllegalArgumentException e) {
			// nop
		}
		// aujourd'hui dans [aujourd'hui, aujourd'hui] = true
		IntervalleDates i1 = new IntervalleDates(Datutil.aujourdhui(), Datutil.aujourdhui());
		// aujourd'hui dans [aujourd'hui, aujourd'hui + 2] = true
		IntervalleDates i2 = new IntervalleDates(Datutil.aujourdhui(),
				Datutil.ajouterJoursADate(Datutil.aujourdhui(), 2));
		// aujourd'hui dans [aujourd'hui - 1, aujourd'hui] = true
		IntervalleDates i3 = new IntervalleDates(Datutil.retirerJoursADate(Datutil.aujourdhui(), 1),
				Datutil.aujourdhui());
		// aujourd'hui dans [min passé, aujourd'hui] = true
		IntervalleDates i4 = new IntervalleDates(LocalDate.MIN, Datutil.aujourdhui());
		// aujourd'hui dans [aujourd'hui, max futur ] = true
		IntervalleDates i5 = new IntervalleDates(Datutil.aujourdhui(), LocalDate.MAX);
		// aujourd'hui dans [min passé, max futur ] = true
		IntervalleDates i6 = new IntervalleDates(LocalDate.MIN, LocalDate.MAX);
		// aujourd'hui dans [aujourd'hui + 1, aujourd'hui + 2] = false
		IntervalleDates i7 = new IntervalleDates(Datutil.ajouterJoursADate(Datutil.aujourdhui(), 1),
				Datutil.ajouterJoursADate(Datutil.aujourdhui(), 2));
		// aujourd'hui dans [aujourd'hui - 2, aujourd'hui - 1] = false
		IntervalleDates i8 = new IntervalleDates(Datutil.retirerJoursADate(Datutil.aujourdhui(), 2),
				Datutil.retirerJoursADate(Datutil.aujourdhui(), 1));
		// date dans intervalle
		System.out.println(IntervalleDates.dateEstDansIntervalleDates(Datutil.aujourdhui(), i1));
		System.out.println(IntervalleDates.dateEstDansIntervalleDates(Datutil.aujourdhui(), i2));
		System.out.println(IntervalleDates.dateEstDansIntervalleDates(Datutil.aujourdhui(), i3));
		System.out.println(IntervalleDates.dateEstDansIntervalleDates(Datutil.aujourdhui(), i4));
		System.out.println(IntervalleDates.dateEstDansIntervalleDates(Datutil.aujourdhui(), i5));
		System.out.println(IntervalleDates.dateEstDansIntervalleDates(Datutil.aujourdhui(), i5));
		System.out.println(IntervalleDates.dateEstDansIntervalleDates(Datutil.aujourdhui(), i6));
		System.out.println(IntervalleDates.dateEstDansIntervalleDates(Datutil.aujourdhui(), i7));
		System.out.println(IntervalleDates.dateEstDansIntervalleDates(Datutil.aujourdhui(), i8));
		// collection triée
		TreeSet<IntervalleDates> set = new TreeSet<>(new ComparateurIntervalleDates());
		set.add(i1);
		set.add(i2);
		set.add(i3);
		set.add(i4);
		set.add(i5);
		set.add(i6);
		set.add(i7);
		set.add(i8);
		System.out.println(set.stream().map(IntervalleDates::toString).collect(Collectors.joining("\n", "[", "]")));
		// intersections
		// i1 = [aujourd'hui, aujourd'hui]
		// i2 = [aujourd'hui, aujourd'hui + 2]
		// i3 = [aujourd'hui - 1, aujourd'hui]
		// i4 = [min passé, aujourd'hui]
		// i5 = [aujourd'hui, max futur ]
		// i6 = [min passé, max futur ]
		// i7 = [aujourd'hui + 1, aujourd'hui + 2]
		// i8 = [aujourd'hui - 2, aujourd'hui - 1]
		System.out.println("i1 avec...");
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i1, i2));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i1, i3));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i1, i4));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i1, i5));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i1, i6));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i1, i7));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i1, i8));
		System.out.println("i7 avec...");
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i7, i1));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i7, i2));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i7, i3));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i7, i4));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i7, i5));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i7, i6));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i7, i8));
		System.out.println("i8 avec...");
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i8, i1));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i8, i2));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i8, i3));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i8, i4));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i8, i5));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i8, i6));
		System.out.println(IntervalleDates.intervallesDatesSIntersectent(i8, i7));
	}
}
