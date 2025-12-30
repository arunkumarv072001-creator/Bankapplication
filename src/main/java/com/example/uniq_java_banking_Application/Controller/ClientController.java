package com.example.uniq_java_banking_Application.Controller;

import com.example.uniq_java_banking_Application.entity.Client;
import com.example.uniq_java_banking_Application.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
    @RequestMapping("/client")
    public class ClientController {

        @Autowired
        private ClientService clientService;

        // Create Client
        @PostMapping("/create")
        public Client createClient(@RequestBody Client client) {
            return clientService.saveClient(client);
        }

        // Get All Clients
        @GetMapping("/all")
        public List<Client> getAllClients() {
            return clientService.getAllClients();
        }

        // Get Client by ID
        @GetMapping("/{id}")
        public Optional<Client> getClientById(@PathVariable Long id) {
            return clientService.getClientById(id);
        }

        // Update Client
        @PutMapping("/update/{id}")
        public Optional<Client> updateClient(@PathVariable Long id, @RequestBody Client client) {
            return clientService.updateClient(id, client);
        }

        // Delete Client
        @DeleteMapping("/delete/{id}")
        public String deleteClient(@PathVariable Long id) {
            clientService.deleteClient(id);
            return "Client deleted successfully";
        }
    }

