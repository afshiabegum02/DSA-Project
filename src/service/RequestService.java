package service;

import java.util.*;
import model.*;
import storage.FileStorage;

public class RequestService {
    private final FileStorage storage;
    private final InventoryService inventory;
    private final List<BloodRequest> requests;
    public RequestService(FileStorage storage,InventoryService inventory) { this.storage=storage; this.inventory=inventory; this.requests=storage.loadRequests(); }
    public BloodRequest create(String patient,String hospital,BloodGroup group,int units) {
        if(patient==null || patient.isBlank() || hospital==null || hospital.isBlank()) throw new IllegalArgumentException("Patient and hospital names are required.");
        if(units<=0) throw new IllegalArgumentException("Units must be greater than zero.");
        String id=String.format("R%03d",requests.size()+1);
        while(find(id).isPresent()) id="R"+(Integer.parseInt(id.substring(1))+1);
        BloodRequest r=new BloodRequest(id,patient.trim(),hospital.trim(),group,units,BloodRequest.Status.PENDING);
        requests.add(r); storage.saveRequests(requests); return r;
    }
    public List<BloodRequest> getAll() { return Collections.unmodifiableList(requests); }
    public Optional<BloodRequest> find(String id) { return requests.stream().filter(r->r.getId().equalsIgnoreCase(id)).findFirst(); }
    public void approve(String id) {
        BloodRequest r=find(id).orElseThrow(()->new IllegalArgumentException("Request not found."));
        if(r.getStatus()!=BloodRequest.Status.PENDING) throw new IllegalArgumentException("Only pending requests can be approved.");
        if(!inventory.hasEnough(r.getBloodGroup(),r.getUnits())) throw new IllegalArgumentException("Insufficient stock. Request cannot be approved.");
        r.setStatus(BloodRequest.Status.APPROVED); storage.saveRequests(requests);
    }
    public void reject(String id) {
        BloodRequest r=find(id).orElseThrow(()->new IllegalArgumentException("Request not found."));
        if(r.getStatus()!=BloodRequest.Status.PENDING) throw new IllegalArgumentException("Only pending requests can be rejected.");
        r.setStatus(BloodRequest.Status.REJECTED); storage.saveRequests(requests);
    }
    public void fulfil(String id) {
        BloodRequest r=find(id).orElseThrow(()->new IllegalArgumentException("Request not found."));
        if(r.getStatus()!=BloodRequest.Status.APPROVED) throw new IllegalArgumentException("Approve the request before fulfilment.");
        inventory.issue(r.getBloodGroup(),r.getUnits()); r.setStatus(BloodRequest.Status.FULFILLED); storage.saveRequests(requests);
    }
}
