import java.util.ArrayList;

public class GymSystem {
    public static final int CAPACITY = 20;

    private final ArrayList<GymMember> members = new ArrayList<>();
    private final ArrayList<EntryRecord> activeEntries = new ArrayList<>();
    private final ArrayList<EntryRecord> visitHistory = new ArrayList<>();

    public void addMember(GymMember member) {
        members.add(member);
    }

    private int indexOfMember(String memberId) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId().equals(memberId)) {
                return i;
            }
        }
        return -1;
    }

    public boolean hasMember(String memberId) {
        return indexOfMember(memberId) != -1;
    }

    public GymMember findMember(String memberId) {
        int index = indexOfMember(memberId);
        if (index == -1) {
            return null;
        }
        return members.get(index);
    }

    public int getInsideCount() {
        return activeEntries.size();
    }

    public boolean isInside(String memberId) {
        for (EntryRecord record : activeEntries) {
            if (record.getEntrant().getId().equals(memberId)) {
                return true;
            }
        }
        return false;
    }

    public int countDailyEntries(String memberId, int day) {
        int count = 0;
        for (EntryRecord record : visitHistory) {
            if (record.getEntrant().getId().equals(memberId) && record.getDay() == day) {
                count++;
            }
        }
        return count;
    }

    public EntryResult checkIn(String memberId, int day) {
        GymMember member = findMember(memberId);
        if (member == null) {
            return new EntryResult(false, "拒絕：查無會員 " + memberId, 0);
        }
        if (getInsideCount() >= CAPACITY) {
            return new EntryResult(false, "拒絕：健身房人數已達上限 20 人", 0);
        }
        if (isInside(memberId)) {
            return new EntryResult(false, "拒絕：" + member.getName() + " 目前已在場內", 0);
        }
        if (countDailyEntries(memberId, day) >= member.getDailyVisitLimit()) {
            return new EntryResult(false, "拒絕：" + member.getName()
                    + " 今日入場次數已達上限 " + member.getDailyVisitLimit() + " 次", 0);
        }

        EntryRecord record = new EntryRecord(member, day);
        activeEntries.add(record);
        visitHistory.add(record);
        return new EntryResult(true, "成功：" + member.getName() + "（" + member.getTypeName()
                + "） 入場，第" + day + "天，費用" + member.getEntryFee() + "元", member.getEntryFee());
    }

    public EntryResult checkOut(String memberId) {
        for (int i = 0; i < activeEntries.size(); i++) {
            Entrant entrant = activeEntries.get(i).getEntrant();
            if (entrant.getId().equals(memberId)) {
                activeEntries.remove(i);
                return new EntryResult(true, "成功：" + entrant.getName()
                        + "（" + entrant.getTypeName() + "） 離場", 0);
            }
        }

        GymMember member = findMember(memberId);
        if (member == null) {
            return new EntryResult(false, "拒絕：查無會員 " + memberId, 0);
        }
        return new EntryResult(false, "拒絕：" + member.getName() + " 目前不在場內", 0);
    }

    public ArrayList<String> entryLines() {
        ArrayList<String> lines = new ArrayList<>();
        for (EntryRecord record : activeEntries) {
            lines.add(formatEntry(record));
        }
        return lines;
    }

    public ArrayList<String> entryLines(Entrant entrant) {
        ArrayList<String> lines = new ArrayList<>();
        for (EntryRecord record : activeEntries) {
            if (record.getEntrant().getId().equals(entrant.getId())) {
                lines.add(formatEntry(record));
            }
        }
        return lines;
    }

    private String formatEntry(EntryRecord record) {
        Entrant entrant = record.getEntrant();
        return entrant.getId() + " " + entrant.getName() + "（" + entrant.getTypeName()
                + "）｜第" + record.getDay() + "天入場";
    }

    public void printEntries() {
        printLines(entryLines(), "目前沒有在場紀錄");
    }

    public void printEntries(Entrant entrant) {
        printLines(entryLines(entrant), entrant.getName() + " 目前沒有在場紀錄");
    }

    private void printLines(ArrayList<String> lines, String emptyMessage) {
        if (lines.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
