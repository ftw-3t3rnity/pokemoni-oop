package kucs;

public class UgunsP extends Pokemons {
    private static final long serialVersionUID = 1L;

    // Papildu privāts atribūts apakšklasei
    private int temperatura;

    // Konstruktors
    public UgunsP(String nosaukums, String treneris, int limenis, int maxDziviba, int temperatura) {
        super(nosaukums, treneris, limenis, maxDziviba);
        this.temperatura = Math.max(5, temperatura);
    }

    // Metodes temperatūrai
    public int dabutTemperatura() {
        return temperatura;
    }

    public void iestatitTemperatura(int temperatura) {
        this.temperatura = Math.max(5, temperatura);
    }

    // Paaugstina temperatūru nākamajam uzbrukumam
    public String uzkarset() {
        temperatura += 10;
        return dabutNosaukums() + " sakarsa! Jaunā temperatūra: " + temperatura + ".";
    }

    // Realizē abstrakto uzbrukuma metodi no Pokemons
    @Override
    public String uzbrukt(Pokemons pretinieks) {
        int bojajumi = dabutLimenis() * 2 + temperatura / 10;
        String rez = dabutNosaukums() + " uzbrūk ar Liesmu vilni (temperatūra: " + temperatura + "°C)!\n";
        rez += pretinieks.sanemtBojajumus(bojajumi);
        return rez;
    }

    @Override
    public String info() {
        return super.info()
                + "\nTips: Uguns"
                + "\nTemperatūra: " + temperatura;
    }
}