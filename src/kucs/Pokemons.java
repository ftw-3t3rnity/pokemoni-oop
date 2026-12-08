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
    	 //Es vēl neko neesmu izdomājis
    }

    public int dabutMaxDziviba() {
        return maxDziviba;
    }

    public void iestatitMaxDziviba(int maxDziviba) {
        //Es vēl neko neesmu izdomājis
    }

    // Abstrakta metode — katrs Pokemona tips uzbrūk pa savam
    public abstract String uzbrukt(Pokemons pretinieks);

    // Saņem bojājumus
    public String sanemtBojajumus(int bojajumi) {
    	 //Es vēl neko neesmu izdomājis
    }

    // Ārstē Pokemonu
    public String dziedet() {
    	 //Es vēl neko neesmu izdomājis
    }

    // Paaugstina līmeni un atjauno pilnu dzīvību
    public String attistit() {
    	 //Es vēl neko neesmu izdomājis
    }

    public String info() {
        return "Nosaukums: " + nosaukums
                + "\nTreneris: " + treneris
                + "\nLīmenis: " + limenis
                + "\nDzīvība: " + dziviba + "/" + maxDziviba;
    }
}