package ui;

import java.util.*;
import model.*;
import service.*;

public class ConsoleMenu {
    private final Scanner sc;
    private final DonorService donors;
    private final InventoryService inventory;
    private final RequestService requests;
    public ConsoleMenu(DonorService donors,InventoryService inventory,RequestService requests,Scanner sc) { this.donors=donors; this.inventory=inventory; this.requests=requests; this.sc=sc; }
    public void start() {
        System.out.println("\n===================================="); System.out.println("       LIFE LINK - BLOOD BANK"); System.out.println("====================================");
        boolean running=true;
        while(running) {
            System.out.println("\n1. Register donor\n2. View donors\n3. Search donors by blood group\n4. Add blood stock\n5. View blood inventory\n6. Create blood request\n7. View blood requests\n8. Approve request\n9. Reject request\n10. Fulfil approved request\n0. Exit");
            int choice=readInt("Choose an option: ");
            try { switch(choice) {
                case 1 -> registerDonor(); case 2 -> showDonors(donors.getAll()); case 3 -> searchDonors();
                case 4 -> addStock(); case 5 -> showInventory(); case 6 -> createRequest(); case 7 -> showRequests();
                case 8 -> changeRequest(true); case 9 -> changeRequest(false); case 10 -> fulfilRequest();
                case 0 -> { running=false; System.out.println("Thank you for using Life Link."); }
                default -> System.out.println("Invalid option. Try again.");
            }} catch(IllegalArgumentException e) { System.out.println("Error: "+e.getMessage()); }
              catch(Exception e) { System.out.println("Something went wrong: "+e.getMessage()); }
        }
    }
    private void registerDonor() {
        String name=readText("Donor name: "); int age=readInt("Age: "); String phone=readText("10-digit phone: "); BloodGroup group=readGroup();
        Donor d=donors.register(name,age,phone,group); System.out.println("Donor registered successfully. ID: "+d.getId());
    }
    private void showDonors(List<Donor> list) {
        if(list.isEmpty()) { System.out.println("No donor records found."); return; }
        System.out.printf("%-8s %-22s %-5s %-15s %-5s%n","ID","NAME","AGE","PHONE","GROUP");
        for(Donor d:list) System.out.println(d);
    }
    private void searchDonors() { BloodGroup g=readGroup(); showDonors(donors.findByGroup(g)); }
    private void addStock() { BloodGroup g=readGroup(); int units=readInt("Units to add: "); inventory.addStock(g,units); System.out.println("Blood stock updated."); }
    private void showInventory() {
        System.out.println("\nBLOOD GROUP     AVAILABLE UNITS");
        for(BloodGroup g:BloodGroup.values()) System.out.printf("%-15s %d%n",g.getLabel(),inventory.getUnits(g));
    }
    private void createRequest() {
        String patient=readText("Patient name: "); String hospital=readText("Hospital name: "); BloodGroup g=readGroup(); int units=readInt("Units required: ");
        BloodRequest r=requests.create(patient,hospital,g,units); System.out.println("Request submitted. Request ID: "+r.getId()+" (PENDING)");
    }
    private void showRequests() {
        if(requests.getAll().isEmpty()) { System.out.println("No requests found."); return; }
        System.out.printf("%-8s %-20s %-20s %-5s %-5s %-10s%n","ID","PATIENT","HOSPITAL","GROUP","UNITS","STATUS");
        for(BloodRequest r:requests.getAll()) System.out.println(r);
    }
    private void changeRequest(boolean approve) { String id=readText("Request ID: "); if(approve) { requests.approve(id); System.out.println("Request approved."); } else { requests.reject(id); System.out.println("Request rejected."); } }
    private void fulfilRequest() { String id=readText("Approved request ID: "); requests.fulfil(id); System.out.println("Request fulfilled and inventory updated."); }
    private BloodGroup readGroup() { return BloodGroup.fromLabel(readText("Blood group (A+, A-, B+, B-, AB+, AB-, O+, O-): ")); }
    private String readText(String prompt) { System.out.print(prompt); return sc.nextLine().trim(); }
    private int readInt(String prompt) { while(true) { try { return Integer.parseInt(readText(prompt)); } catch(NumberFormatException e) { System.out.println("Please enter a valid whole number."); } } }
}
