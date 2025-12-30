package com.example.uniq_java_banking_Application.Controller;

import com.example.uniq_java_banking_Application.entity.Manager;
import com.example.uniq_java_banking_Application.service.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/managers")
public class ManagerController {

    @Autowired
    private ManagerService managerService;

    // Create Manager
    @PostMapping("/create")
    public Manager createManager(@RequestBody Manager manager) {
        return managerService.save(manager);
    }

    // Get All Managers
    @GetMapping("/all")
    public List<Manager> getAllManagers() {
        return managerService.getAllManagers();
    }

    // Get Manager by ID
    @GetMapping("/{id}")
    public Manager getManagerById(@PathVariable Long id) {
        return managerService.getManagerById(id);
    }
}
