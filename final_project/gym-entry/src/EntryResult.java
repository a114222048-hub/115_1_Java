public class EntryResult {
    private final boolean success;
    private final String message;
    private final int fee;

    public EntryResult(boolean success, String message, int fee) {
        this.success = success;
        this.message = message;
        this.fee = fee;
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public int getFee() { return fee; }
}
