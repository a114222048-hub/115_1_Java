public abstract class GymMember implements Entrant {
    private final String id;
    private final String name;

    public GymMember(String id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String getId() { return id; }

    @Override
    public String getName() { return name; }

    public abstract String getTypeName();
    public abstract int getEntryFee();
    public abstract int getDailyVisitLimit();
}
