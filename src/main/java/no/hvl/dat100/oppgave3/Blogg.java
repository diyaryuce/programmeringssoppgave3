package no.hvl.dat100.oppgave3;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave1.*;

public class Blogg {
    // 3. a)
    private Innlegg[] innleggstabell;
    private int nesteledig;

    // 3. b)
	public Blogg() {
		innleggstabell = new Innlegg[20];
        nesteledig = 0;
	}

	public Blogg(int lengde) {
        innleggstabell = new Innlegg[lengde];
        nesteledig = 0;
	}

    // 3. c)
	public int getAntall() {
		return nesteledig;
	}

    // 3. d)
	public Innlegg[] getSamling() {
		return innleggstabell;
	}

    // 3. e)
	public int finnInnlegg(Innlegg innlegg) {
		for (int i = 0; i < nesteledig; i++) {
            if (innleggstabell[i].erLik(innlegg)) {
                return i;
            }
        }
        return -1;
	}

    // 3. f)
	public boolean finnes(Innlegg innlegg) {
        for (int i = 0; i < nesteledig; i++) {
            if (innleggstabell[i].erLik(innlegg)) {
                return true;
            }
        }
        return false;
	}

    // 3. g)
	public boolean ledigPlass() {
		return innleggstabell.length > nesteledig;
	}

    // 3. h)
	public boolean leggTil(Innlegg innlegg) {
        if (finnes(innlegg)) {
            return false;
        } else if (!ledigPlass()) {
            return false;
        }
        innleggstabell[nesteledig] = innlegg;
        nesteledig++;
        return true;
	}

    // 3. i)
	public String toString() {
        String result = nesteledig + "\n";

        for (int i = 0; i < nesteledig; i++) {
            result += innleggstabell[i].toString();
        }
        return result;
	}

	// valgfrie oppgaver nedenfor
	// 3. j)
	public void utvid() {
		Innlegg[] storreinntab = new Innlegg[innleggstabell.length * 2];
        for (int i = 0; i < nesteledig; i++) {
            storreinntab[i] = innleggstabell[i];
        }
        innleggstabell = storreinntab;
	}

    // 3. k)
	public boolean leggTilUtvid(Innlegg innlegg) {
        if (finnes(innlegg)) {
            return false;
        } else if (!ledigPlass()) {
            utvid();
        }
        innleggstabell[nesteledig] = innlegg;
        nesteledig++;
        return true;
	}

    // 3. i)
	public boolean slett(Innlegg innlegg) {
        if (!finnes(innlegg)) return false;
        int pos = finnInnlegg(innlegg);
        if (pos >= 0) {
            nesteledig--;
            innleggstabell[pos] = innleggstabell[nesteledig];
            innleggstabell[nesteledig] = null;
            return true;
        }
        return false;
	}
	
	public int[] search(String keyword) {
		return null;

	}
}