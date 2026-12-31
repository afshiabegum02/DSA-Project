package model;

public class BloodRequest {
    public enum Status { PENDING, APPROVED, REJECTED, FULFILLED }
    private final String id;
    private final String patientName;
    private final String hospital;
    private final BloodGroup bloodGroup;
    private final int units;
    private Status status;

    public BloodRequest(String id, String patientName, String hospital, BloodGroup bloodGroup, int units, Status status) {
        this.id=id; this.patientName=patientName; this.hospital=hospital; this.bloodGroup=bloodGroup; this.units=units; this.status=status;
    }
    public String getId() { return id; }
    public String getPatientName() { return patientName; }
    public String getHospital() { return hospital; }
    public BloodGroup getBloodGroup() { return bloodGroup; }
    public int getUnits() { return units; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status=status; }
    public String toCsv() { return id+","+patientName.replace(","," ")+","+hospital.replace(","," ")+","+bloodGroup.getLabel()+","+units+","+status; }
    public static BloodRequest fromCsv(String line) {
        String[] p=line.split(",",-1);
        return new BloodRequest(p[0],p[1],p[2],BloodGroup.fromLabel(p[3]),Integer.parseInt(p[4]),Status.valueOf(p[5]));
    }
    @Override public String toString() {
        return String.format("%-8s %-20s %-20s %-5s %-5d %-10s",id,patientName,hospital,bloodGroup.getLabel(),units,status);
    }
}
