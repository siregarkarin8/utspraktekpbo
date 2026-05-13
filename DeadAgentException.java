public class DeadAgentException extends Exception {
    // Komentar penjelas: Custom Exception untuk kondisi Agent mati
    public DeadAgentException(String message) {
        super(message);
    }
}