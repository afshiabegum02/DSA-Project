package service;

import java.util.*;
import model.*;
import storage.FileStorage;

public class DonorService {
    private final FileStorage storage;
    private final List<Donor> donors;
    public DonorService(FileStorage storage) { this.storage=storage; this.donors=storage.loadDonors(); }
    public Donor register(String name,int age,String phone,BloodGroup group) {
        if(name==null || name.isBlank()) throw new IllegalArgumentException("Name cannot be empty.");
        if(age<18 || age>65) throw new IllegalArgumentException("For this prototype, donor age must be between 18 and 65.");
        if(phone==null || !phone.matches("[0-9]{10}")) throw new IllegalArgumentException("Enter a valid 10-digit phone number.");
        String id=String.format("D%03d", donors.size()+1);
        while(findById(id).isPresent()) id="D"+(Integer.parseInt(id.substring(1))+1);
        Donor d=new Donor(id,name.trim(),age,phone,group); donors.add(d); storage.saveDonors(donors); return d;
    }
    public List<Donor> getAll() { return Collections.unmodifiableList(donors); }
    public Optional<Donor> findById(String id) { return donors.stream().filter(d->d.getId().equalsIgnoreCase(id)).findFirst(); }
    public List<Donor> findByGroup(BloodGroup group) { List<Donor> out=new ArrayList<>(); for(Donor d:donors) if(d.getBloodGroup()==group) out.add(d); return out; }
}
