package com.example.erp_management_System.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.erp_management_System.entity.Inventory;
import com.example.erp_management_System.repository.InventoryRepository;
@Service
public class InventoryService {
    @Autowired
    private InventoryRepository repository;
    public Inventory saveInventory(Inventory inventory){
        return repository.save(inventory);
    }
    public List<Inventory> getAllInventory(){
        return repository.findAll();
    }
    public void deleteInventory(Long id){
        repository.deleteById(id);
    }
    public long getInventoryCount() {
    return repository.count();
}
}
