package model;

public class Donor {
    private final String id;
    private String name;
    private int age;
    private String phone;
    private BloodGroup bloodGroup;

    public Donor(String id, String name, int age, String phone, BloodGroup bloodGroup) {
        this.id = id; this.name = name; this.age = age; this.phone = phone; this.bloodGroup = bloodGroup;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getPhone() { return phone; }
    public BloodGroup getBloodGroup() { return bloodGroup; }
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public String toCsv() { return id + "," + name.replace(",", " ") + "," + age + "," + phone + "," + bloodGroup.getLabel(); }
    public static Donor fromCsv(String line) {
        String[] p = line.split(",", -1);
        return new Donor(p[0], p[1], Integer.parseInt(p[2]), p[3], BloodGroup.fromLabel(p[4]));
    }
    @Override public String toString() {
        return String.format("%-8s %-22s %-5d %-15s %-5s", id, name, age, phone, bloodGroup.getLabel());
    }
}
