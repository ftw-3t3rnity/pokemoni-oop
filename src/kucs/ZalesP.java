package kucs;

public class ZalesP extends Pokemons {
    private static final long serialVersionUID = 1L;

    // Papildu privāts atribūts apakšklasei
    private int saknuSpeks;

    // Konstruktors
    public ZalesP(String nosaukums, String treneris, int limenis, int maxDziviba, int saknuSpeks) {
        super(nosaukums, treneris, limenis, maxDziviba);
        this.saknuSpeks = Math.max(5, saknuSpeks);
    }

    // Metodes sakņu spēkam
    public int dabutSaknuSpeks() {
        return saknuSpeks;
    }

    public void iestatitSaknuSpeks(int saknuSpeks) {
        this.saknuSpeks = Math.max(5, saknuSpeks);
    }

    // Paaugstina sakņu spēku nākamajam uzbrukumam
    public String fotosinteze() {
        saknuSpeks += 10;
        return dabutNosaukums() + " veica fotosintēzi! Jaunais sakņu spēks: " + saknuSpeks + ".";
    }

    // Realizē abstrakto uzbrukuma metodi no Pokemons
    @Override
    public String uzbrukt(Pokemons pretinieks) {
        int bojajumi = dabutLimenis() * 2 + saknuSpeks / 5;
        String rez = dabutNosaukums() + " uzbrūk ar Sakņu triecienu (sakņu spēks: " + saknuSpeks + ")!\n";
        rez += pretinieks.sanemtBojajumus(bojajumi);
        return rez;
    }

    @Override
    public String info() {
        return super.info()
                + "\nTips: Zāles"
                + "\nSakņu spēks: " + saknuSpeks;
    }
}