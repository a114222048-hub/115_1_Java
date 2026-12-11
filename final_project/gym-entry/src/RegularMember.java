public class RegularMember extends GymMember {
    public RegularMember(String id, String name) {
        super(id, name);
    }

    @Override
    public String getTypeName() { return "一般會員"; }

    @Override
    public int getEntryFee() { return 200; }

    @Override
    public int getDailyVisitLimit() { return 1; }
}
