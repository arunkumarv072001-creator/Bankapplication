package com.example.uniq_java_banking_Application.service;


import com.example.uniq_java_banking_Application.entity.Manager;

import java.util.List;

public interface ManagerService {

    Manager createManager(Manager manager);

    List<Manager> getAllManagers();

    Manager getManagerById(Long id);

    Manager save(Manager manager);
}
