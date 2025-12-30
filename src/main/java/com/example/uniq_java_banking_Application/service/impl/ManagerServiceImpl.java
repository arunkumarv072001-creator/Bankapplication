package com.example.uniq_java_banking_Application.service.impl;


import com.example.uniq_java_banking_Application.entity.Manager;
import com.example.uniq_java_banking_Application.enums.Role;
import com.example.uniq_java_banking_Application.repository.ManagerRepository;
import com.example.uniq_java_banking_Application.service.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManagerServiceImpl implements ManagerService {

    @Autowired
    private ManagerRepository managerRepository;



    @Override
    public Manager createManager(Manager manager) {

        // Default role if not provided
        if (manager.getRole() == null) {
            manager.setRole(Role.STAFF);
        }

        return managerRepository.save(manager);
    }

    @Override
    public List<Manager> getAllManagers() {
        return managerRepository.findAll();
    }

    @Override
    public Manager getManagerById(Long id) {
        return managerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Manager not found"));
    }

    @Override
    public Manager save(Manager manager) {
        return null;
    }
}