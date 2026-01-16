package com.supnum.servermonitoring.rest.service;

import com.supnum.servermonitoring.rest.model.Server;
import com.supnum.servermonitoring.rest.repository.ServerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServerService {

    @Autowired
    private ServerRepository serverRepository;

    public Server createServer(Server server) {
        if (serverRepository.findByName(server.getName()) != null) {
            throw new RuntimeException("Server with name " + server.getName() + " already exists");
        }
        return serverRepository.save(server);
    }

    public List<Server> getAllServers() {
        return serverRepository.findAll();
    }

    public Server renameServer(Long id, String newName) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        server.setName(newName);
        return serverRepository.save(server);
    }

    public Boolean getServerStatus(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        return server.getStatus();
    }

    public Server startServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        server.setStatus(true);
        return serverRepository.save(server);
    }

    public Server stopServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        server.setStatus(false);
        return serverRepository.save(server);
    }

    public void deleteServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Server not found"));
        
        if (server.getStatus()) {
            throw new RuntimeException("Cannot delete a running server");
        }
        
        serverRepository.delete(server);
    }
}