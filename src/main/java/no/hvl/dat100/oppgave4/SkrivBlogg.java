package no.hvl.dat100.oppgave4;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave3.*;

public class SkrivBlogg {

	public static boolean skriv(Blogg samling, String mappe, String filnavn) {
        try {
            PrintWriter writer = new PrintWriter(mappe + ", " + filnavn);

            writer.write(samling.toString());

            return true;
        } catch (FileNotFoundException e) {
            System.out.println("Kunne ikke åpne filen: " + e.getMessage());
            return false;
        }
	}
}
