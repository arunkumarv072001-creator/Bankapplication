package com.example.uniq_java_banking_Application.service;

import com.example.uniq_java_banking_Application.enums.DocumentType;
import com.example.uniq_java_banking_Application.entity.Client;
import org.springframework.stereotype.Service;

import com.example.uniq_java_banking_Application.entity.Client;
import com.example.uniq_java_banking_Application.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Optional;

import static com.example.uniq_java_banking_Application.enums.DocumentType.*;
import static org.aspectj.lang.reflect.DeclareAnnotation.Kind.Type;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    // Enum switch method
//    public String getDetails(DocumentType type) {
//
//        return switch (type) {
//            case AADHAAR -> "Aadhaar card Document";
//            case PAN -> "PAN card Document";
//            case PASSPORT -> "Passport Document";
//            case VOTER_ID -> "Voter ID Document";
//            default -> throw new IllegalStateException("Unexpected value: " + type);
//        };
//    }

    public Client saveClient(Client client) {
        return clientRepository.save(client);
    }

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Optional<Client> getClientById(Long id) {
        return clientRepository.findById(id);
    }

    public Optional<Client> updateClient(Long id, Client client) {
        return clientRepository.findById(id)
                .map(existing -> {
                    existing.setName(client.getName());
                    existing.setAddress(client.getAddress());
                    existing.setPhone(client.getPhone());
                    existing.setIncome(client.getIncome());
                    existing.setCreditScore(client.getCreditScore());
                    return clientRepository.save(existing);
                });
    }

    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }
}