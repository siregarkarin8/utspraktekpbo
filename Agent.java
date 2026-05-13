public abstract class Agent {
    protected String name;
    private int hp;

    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) throws DeadAgentException {
        // Komentar penjelas: Validasi HP, jika <= 0 lempar custom exception
        if (hp <= 0) {
            throw new DeadAgentException("Agent " + name + " sudah mati!");
        }
        this.hp = hp;
    }

    // Komentar penjelas: Method abstrak yang wajib dioverride oleh subclass
    public abstract void ultimateSkill();
}