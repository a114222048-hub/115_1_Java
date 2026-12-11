public class StudentMember extends GymMember {
    public StudentMember(String id, String name) {
        super(id, name);
    }

    @Override
    public String getTypeName() { return "學生會員"; }

    @Override
    public int getEntryFee() { return 120; }

    @Override
    public int getDailyVisitLimit() { return 2; }
}
