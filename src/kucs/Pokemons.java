package kucs;

import java.io.Serializable;

public abstract class Pokemons implements Serializable {
    private static final long serialVersionUID = 1L;

    // Privāti atribūti
    private String nosaukums;
    private String treneris;
    private int limenis;
    private int dziviba;
    private int maxDziviba;

    // Konstruktors
    public Pokemons(String nosaukums, String treneris, int limenis, int maxDziviba) {
        this.nosaukums = nosaukums;
        this.treneris = treneris;
        this.limenis = Math.max(1, limenis);
        this.maxDziviba = Math.max(10, maxDziviba);
        this.dziviba = this.maxDziviba;
    }

    // Metodes
    public String dabutNosaukums() {
        return nosaukums;
    }

    public void iestatitNosaukums(String nosaukums) {
        this.nosaukums = nosaukums;
    }

    public String dabutTreneris() {
        return treneris;
    }

    public void iestatitTreneris(String treneris) {
        this.treneris = treneris;
    }

    public int dabutLimenis() {
        return limenis;
    }

    public void iestatitLimenis(int limenis) {
        this.limenis = Math.max(1, limenis);
    }

    public int dabutDziviba() {
        return dziviba;
    }

    public void iestatitDziviba(int dziviba) {
    	if (dziviba < 0) {
            this.dziviba = 0;
        } else if (dziviba > this.maxDziviba) {
            this.dziviba = this.maxDziviba;
        } else {
            this.dziviba = dziviba;
        }
    }

    public int dabutMaxDziviba() {
        return maxDziviba;
    }

    public void iestatitMaxDziviba(int maxDziviba) {
    	this.maxDziviba = Math.max(10, maxDziviba);
        if (this.dziviba > this.maxDziviba) {
            this.dziviba = this.maxDziviba;
        }
    }

    // Abstrakta metode — katrs Pokemona tips uzbrūk pa savam
    public abstract String uzbrukt(Pokemons pretinieks);

    // Saņem bojājumus
    public String sanemtBojajumus(int bojajumi) {
    	if (dziviba <= 0) {
            return nosaukums + " jau ir bezsamaņā.";
        }
        if (bojajumi <= 0) {
            return nosaukums + " nesaņēma bojājumus.";
        }
        if (Math.random() < 0.20) {
            return nosaukums + " izvairījās no uzbrukuma!";
        }
        iestatitDziviba(dziviba - bojajumi);
        return nosaukums + " saņēma " + bojajumi + " bojājumus (HP: " + dziviba + "/" + maxDziviba + ").";
    }

    // Ārstē Pokemonu
    public String dziedet() {
    	if (dziviba <= 0) {
            return nosaukums + " ir bezsamaņā un nevar izārstēties.";
        }
        iestatitDziviba(dziviba + 15);
        return nosaukums + " izārstējās (HP: " + dziviba + "/" + maxDziviba + ").";
    }

    // Paaugstina līmeni un atjauno pilnu dzīvību
    public String attistit() {
    	limenis++;
        maxDziviba += 15;
        dziviba = maxDziviba;
        return nosaukums + " attīstījās līdz " + limenis + ". līmenim (HP: " + dziviba + "/" + maxDziviba + ").";
    }

    public String info() {
        return "Nosaukums: " + nosaukums
                + "\nTreneris: " + treneris
                + "\nLīmenis: " + limenis
                + "\nDzīvība: " + dziviba + "/" + maxDziviba;
    }
}