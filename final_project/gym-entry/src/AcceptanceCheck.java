import java.util.ArrayList;

public class AcceptanceCheck {
    private static int passed = 0;
    private static int total = 0;

    public static void main(String[] args) {
        System.out.println("=== 健身房入場系統 驗收檢查（spec v1.0） ===");
        ac11(); ac12(); ac13(); ac14(); ac15(); ac16(); ac17();
        ac21(); ac22(); ac31(); ac32(); ac33();
        System.out.println("=== 通過 " + passed + " / " + total + " 條 ===");
    }

    private static void check(String acId, String description, boolean condition) {
        total++;
        if (condition) {
            passed++;
            System.out.println("PASS " + acId + " " + description);
        } else {
            System.out.println("FAIL " + acId + " " + description);
        }
    }

    private static GymSystem newSystem() {
        GymSystem system = new GymSystem();
        system.addMember(new RegularMember("M-001", "王小明"));
        system.addMember(new StudentMember("M-002", "林小華"));
        system.addMember(new PremiumMember("M-003", "陳先生"));
        return system;
    }

    private static void ac11() {
        GymSystem system = newSystem();
        EntryResult result = system.checkIn("M-001", 1);
        check("AC-1.1", "一般會員入場費200元且場內人數為1",
                result.isSuccess() && result.getFee() == 200
                        && result.getMessage().equals("成功：王小明（一般會員） 入場，第1天，費用200元")
                        && system.getInsideCount() == 1);
    }

    private static void ac12() {
        GymSystem system = newSystem();
        EntryResult result = system.checkIn("M-002", 2);
        check("AC-1.2", "學生會員入場費120元",
                result.isSuccess() && result.getFee() == 120);
    }

    private static void ac13() {
        GymSystem system = newSystem();
        EntryResult result = system.checkIn("M-003", 1);
        check("AC-1.3", "VIP入場免費",
                result.isSuccess() && result.getFee() == 0);
    }

    private static void ac14() {
        GymSystem system = newSystem();
        EntryResult result = system.checkIn("M-99", 1);
        check("AC-1.4", "不存在會員拒絕且場內人數不變",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：查無會員 M-99")
                        && system.getInsideCount() == 0);
    }

    private static void ac15() {
        GymSystem system = newSystem();
        for (int i = 1; i <= 20; i++) {
            RegularMember member = new RegularMember("X-" + i, "會員" + i);
            system.addMember(member);
            system.checkIn(member.getId(), 1);
        }
        EntryResult result = system.checkIn("M-001", 1);
        check("AC-1.5", "場內20人時拒絕新入場",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：健身房人數已達上限 20 人")
                        && system.getInsideCount() == 20);
    }

    private static void ac16() {
        GymSystem system = newSystem();
        system.checkIn("M-001", 1);
        EntryResult result = system.checkIn("M-001", 1);
        check("AC-1.6", "已在場內時拒絕重複入場",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：王小明 目前已在場內")
                        && system.getInsideCount() == 1);
    }

    private static void ac17() {
        GymSystem system = newSystem();
        system.checkIn("M-001", 3);
        system.checkOut("M-001");
        EntryResult result = system.checkIn("M-001", 3);
        check("AC-1.7", "一般會員同日離場後重入達每日上限",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：王小明 今日入場次數已達上限 1 次")
                        && system.getInsideCount() == 0);
    }

    private static void ac21() {
        GymSystem system = newSystem();
        system.checkIn("M-001", 1);
        EntryResult result = system.checkOut("M-001");
        check("AC-2.1", "離場成功並更新場內人數",
                result.isSuccess()
                        && result.getMessage().equals("成功：王小明（一般會員） 離場")
                        && system.getInsideCount() == 0);
    }

    private static void ac22() {
        GymSystem system = newSystem();
        EntryResult result = system.checkOut("M-001");
        check("AC-2.2", "不在場內時離場拒絕",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：王小明 目前不在場內")
                        && system.getInsideCount() == 0);
    }

    private static void ac31() {
        GymSystem system = newSystem();
        system.checkIn("M-001", 1);
        system.checkIn("M-002", 2);
        ArrayList<String> lines = system.entryLines();
        check("AC-3.1", "查詢全部依入場先後列出兩行",
                lines.size() == 2
                        && lines.get(0).equals("M-001 王小明（一般會員）｜第1天入場")
                        && lines.get(1).equals("M-002 林小華（學生會員）｜第2天入場"));
    }

    private static void ac32() {
        GymSystem system = newSystem();
        GymMember wang = system.findMember("M-001");
        system.checkIn("M-001", 1);
        system.checkIn("M-002", 2);
        ArrayList<String> lines = system.entryLines(wang);
        check("AC-3.2", "查詢指定會員只列出該會員",
                lines.size() == 1
                        && lines.get(0).startsWith("M-001 "));
    }

    private static void ac33() {
        GymSystem system = newSystem();
        GymMember wang = system.findMember("M-001");
        check("AC-3.3", "沒有在場紀錄時兩種查詢清單皆為空",
                system.entryLines().isEmpty()
                        && system.entryLines(wang).isEmpty());
    }
}
