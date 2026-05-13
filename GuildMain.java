public class GuildMain {
    public static void main(String[] args) {
        // Komentar penjelas: Upcasting ke array Agent[]
        Agent[] agents = {
            new Hacker("ZeroCool", 100),
            new Cyborg("MetalX", 120)
        };

        // Komentar penjelas: Polymorphism untuk eksekusi skill
        for (Agent agent : agents) {
            agent.ultimateSkill();

            // Komentar penjelas: instanceof untuk cek apakah agent bisa hack
            if (agent instanceof Hackable) {
                // Komentar penjelas: Downcasting ke Hackable
                Hackable hackableAgent = (Hackable) agent;
                hackableAgent.bypassFirewall();
            }
        }

        // Komentar penjelas: Uji setter HP dengan try-catch agar exception tertangkap
        try {
            agents[0].setHp(-10); // Serang sampai HP minus
        } catch (DeadAgentException e) {
            System.out.println("Exception tertangkap: " + e.getMessage());
        }
    }
}