public class Cyborg extends Agent {
    public Cyborg(String name, int hp) {
        super(name, hp);
    }

    @Override
    public void ultimateSkill() {
        // Komentar penjelas: Override skill khusus Cyborg
        System.out.println(name + ": Menembakkan Laser Plasma!");
    }
}