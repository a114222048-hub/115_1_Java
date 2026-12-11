public class PremiumMember extends GymMember {
    public PremiumMember(String id, String name) {
        super(id, name);
    }

    @Override
    public String getTypeName() { return "VIP會員"; }

    @Override
    public int getEntryFee() { return 0; }

    @Override
    public int getDailyVisitLimit() { return 3; }
}
