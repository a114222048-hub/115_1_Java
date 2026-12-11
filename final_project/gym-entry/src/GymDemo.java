public class GymDemo {
    public static void main(String[] args) {
        GymSystem system = new GymSystem();
        RegularMember wang = new RegularMember("M-001", "王小明");
        StudentMember lin = new StudentMember("M-002", "林小華");
        system.addMember(wang);
        system.addMember(lin);

        System.out.println(system.checkIn("M-001", 1).getMessage());
        System.out.println(system.checkIn("M-002", 1).getMessage());
        system.printEntries();
        system.printEntries(wang);
        System.out.println(system.checkOut("M-001").getMessage());
    }
}
