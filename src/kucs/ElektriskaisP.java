package kucs;

public class ElektriskaisP extends Pokemons {
    private static final long serialVersionUID = 1L;

    // Papildu privāts atribūts apakšklasei
    private int spriegums;

    // Konstruktors
    public ElektriskaisP(String nosaukums, String treneris, int limenis, int maxDziviba, int spriegums) {
        super(nosaukums, treneris, limenis, maxDziviba);
        this.spriegums = Math.max(5, spriegums);
    }

    // Metodes spriegumam
    public int dabutSpriegums() {
        return spriegums;
    }

    public void iestatitSpriegums(int spriegums) {
        this.spriegums = Math.max(5, spriegums);
    }

    // Paaugstina spriegumu nākamajam uzbrukumam
    public String parladet() {
        spriegums += 10;
        return dabutNosaukums() + " pārlādējās! Jaunais spriegums: " + spriegums + ".";
    }

    // Realizē abstrakto uzbrukuma metodi no Pokemons
    @Override
    public String uzbrukt(Pokemons pretinieks) {
        int bojajumi = dabutLimenis() * 2 + spriegums / 5;
        String rez = dabutNosaukums() + " uzbrūk ar Zibens triecienu (spriegums: " + spriegums + ")!\n";
        rez += pretinieks.sanemtBojajumus(bojajumi);
        return rez;
    }
    
    @Override
    public String info() {
        return super.info()
                + "\nTips: Elektriskais"
                + "\nSpriegums: " + spriegums;
    }
}