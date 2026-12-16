package kucs;

public class UdensP extends Pokemons {
    private static final long serialVersionUID = 1L;

    // Papildu privāts atribūts apakšklasei
    private int spiediens;

    // Konstruktors
    public UdensP(String nosaukums, String treneris, int limenis, int maxDziviba, int spiediens) {
        super(nosaukums, treneris, limenis, maxDziviba);
        this.spiediens = Math.max(5, spiediens);
    }

    // Metodes spiedienam
    public int dabutSpiediens() {
        return spiediens;
    }

    public void iestatitSpiediens(int spiediens) {
        this.spiediens = Math.max(5, spiediens);
    }

    // Paaugstina ūdens spiedienu nākamajam uzbrukumam
    public String uzsuktUdeni() {
        spiediens += 10;
        return dabutNosaukums() + " uzsūca ūdeni! Jaunais spiediens: " + spiediens + ".";
    }

    // Realizē abstrakto uzbrukuma metodi no Pokemons
    @Override
    public String uzbrukt(Pokemons pretinieks) {
        int bojajumi = dabutLimenis() * 2 + spiediens / 5;
        String rez = dabutNosaukums() + " uzbrūk ar Ūdens strūklu (spiediens: " + spiediens + ")!\n";
        rez += pretinieks.sanemtBojajumus(bojajumi);
        return rez;
    }

    @Override
    public String info() {
        return super.info()
                + "\nTips: Ūdens"
                + "\nSpiediens: " + spiediens;
    }
}