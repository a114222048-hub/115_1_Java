public class EntryRecord {
    private final Entrant entrant;
    private final int day;

    public EntryRecord(Entrant entrant, int day) {
        this.entrant = entrant;
        this.day = day;
    }

    public Entrant getEntrant() { return entrant; }
    public int getDay() { return day; }
}
