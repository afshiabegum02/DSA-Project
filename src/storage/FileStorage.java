package storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import model.*;

public class FileStorage {
    private final Path dataDir = Paths.get("data");
    private final Path donorsFile = dataDir.resolve("donors.csv");
    private final Path inventoryFile = dataDir.resolve("inventory.csv");
    private final Path requestsFile = dataDir.resolve("requests.csv");

    public FileStorage() {
        try {
            Files.createDirectories(dataDir);
            createIfMissing(donorsFile, "id,name,age,phone,bloodGroup");
            createIfMissing(requestsFile, "id,patientName,hospital,bloodGroup,units,status");
            if (!Files.exists(inventoryFile)) {
                List<String> rows = new ArrayList<>(); rows.add("bloodGroup,units");
                for (BloodGroup g : BloodGroup.values()) rows.add(g.getLabel()+",0");
                Files.write(inventoryFile, rows, StandardCharsets.UTF_8);
            }
        } catch (IOException e) { throw new IllegalStateException("Unable to initialize data files: " + e.getMessage(), e); }
    }
    private void createIfMissing(Path path, String header) throws IOException {
        if (!Files.exists(path)) Files.write(path, List.of(header), StandardCharsets.UTF_8);
    }
    private List<String> read(Path path) {
        try { List<String> all=Files.readAllLines(path,StandardCharsets.UTF_8); return all.size()<=1 ? new ArrayList<>() : new ArrayList<>(all.subList(1,all.size())); }
        catch(IOException e) { throw new IllegalStateException("Unable to read " + path + ": " + e.getMessage(),e); }
    }
    private void write(Path path, String header, List<String> rows) {
        List<String> all=new ArrayList<>(); all.add(header); all.addAll(rows);
        try { Files.write(path,all,StandardCharsets.UTF_8); }
        catch(IOException e) { throw new IllegalStateException("Unable to write " + path + ": " + e.getMessage(),e); }
    }
    public List<Donor> loadDonors() { List<Donor> out=new ArrayList<>(); for(String s:read(donorsFile)) if(!s.isBlank()) out.add(Donor.fromCsv(s)); return out; }
    public void saveDonors(List<Donor> donors) { List<String> rows=new ArrayList<>(); for(Donor d:donors) rows.add(d.toCsv()); write(donorsFile,"id,name,age,phone,bloodGroup",rows); }
    public Map<BloodGroup,Integer> loadInventory() {
        Map<BloodGroup,Integer> map=new EnumMap<>(BloodGroup.class); for(BloodGroup g:BloodGroup.values()) map.put(g,0);
        for(String s:read(inventoryFile)) if(!s.isBlank()) { String[] p=s.split(","); map.put(BloodGroup.fromLabel(p[0]),Integer.parseInt(p[1])); }
        return map;
    }
    public void saveInventory(Map<BloodGroup,Integer> inventory) {
        List<String> rows=new ArrayList<>(); for(BloodGroup g:BloodGroup.values()) rows.add(g.getLabel()+","+inventory.getOrDefault(g,0));
        write(inventoryFile,"bloodGroup,units",rows);
    }
    public List<BloodRequest> loadRequests() { List<BloodRequest> out=new ArrayList<>(); for(String s:read(requestsFile)) if(!s.isBlank()) out.add(BloodRequest.fromCsv(s)); return out; }
    public void saveRequests(List<BloodRequest> requests) { List<String> rows=new ArrayList<>(); for(BloodRequest r:requests) rows.add(r.toCsv()); write(requestsFile,"id,patientName,hospital,bloodGroup,units,status",rows); }
}
