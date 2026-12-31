package model;

public enum BloodGroup {
    A_POSITIVE("A+"), A_NEGATIVE("A-"), B_POSITIVE("B+"), B_NEGATIVE("B-"),
    AB_POSITIVE("AB+"), AB_NEGATIVE("AB-"), O_POSITIVE("O+"), O_NEGATIVE("O-");

    private final String label;
    BloodGroup(String label) { this.label = label; }
    public String getLabel() { return label; }

    public static BloodGroup fromLabel(String value) {
        for (BloodGroup group : values()) {
            if (group.label.equalsIgnoreCase(value.trim())) return group;
        }
        throw new IllegalArgumentException("Invalid blood group. Use A+, A-, B+, B-, AB+, AB-, O+, or O-.");
    }
}
