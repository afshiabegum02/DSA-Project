package service;

import java.util.*;
import model.BloodGroup;
import storage.FileStorage;

public class InventoryService {
    private final FileStorage storage;
    private final Map<BloodGroup,Integer> stock;
    public InventoryService(FileStorage storage) { this.storage=storage; this.stock=storage.loadInventory(); }
    public void addStock(BloodGroup group,int units) { if(units<=0) throw new IllegalArgumentException("Units must be greater than zero."); stock.put(group,stock.get(group)+units); storage.saveInventory(stock); }
    public int getUnits(BloodGroup group) { return stock.getOrDefault(group,0); }
    public boolean hasEnough(BloodGroup group,int units) { return units>0 && getUnits(group)>=units; }
    public void issue(BloodGroup group,int units) { if(!hasEnough(group,units)) throw new IllegalArgumentException("Insufficient stock."); stock.put(group,getUnits(group)-units); storage.saveInventory(stock); }
    public Map<BloodGroup,Integer> getAll() { return Collections.unmodifiableMap(stock); }
}
