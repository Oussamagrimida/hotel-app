package com.hotel.service;

import com.hotel.dao.ClientRepository;
import com.hotel.entity.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public Client save(Client client) {
        if (client.getEmail() == null || client.getEmail().isBlank()) {
            throw new IllegalArgumentException("L'email est obligatoire");
        }
        if (clientRepository.existsByEmail(client.getEmail().trim())) {
            throw new IllegalArgumentException("Un client avec cet email existe déjà");
        }
        client.setEmail(client.getEmail().trim());
        return clientRepository.save(client);
    }

    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public void delete(Long id) {
        clientRepository.deleteById(id);
    }
}