public class Hacker extends Agent implements Hackable {
    public Hacker(String name, int hp) {
        super(name, hp);
    }

    @Override
    public void ultimateSkill() {
        // Komentar penjelas: Override skill khusus Hacker
        System.out.println(name + ": Menyebarkan Virus EMP!");
    }

    @Override
    public void bypassFirewall() {
        // Komentar penjelas: Implementasi method dari interface Hackable
        System.out.println(name + ": Firewall jebol dalam 3 detik.");
    }
}