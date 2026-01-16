package com.supnum.servermonitoring.rest.controller;

import com.supnum.servermonitoring.rest.model.Server;
import com.supnum.servermonitoring.rest.service.ServerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
@Tag(name = "Server Management", description = "Endpoints for managing servers")
public class ServerController {

    @Autowired
    private ServerService serverService;

    @PostMapping
    @Operation(summary = "Create a new server")
    public ResponseEntity<Server> createServer(@RequestBody Server server) {
        return ResponseEntity.ok(serverService.createServer(server));
    }

    @GetMapping
    @Operation(summary = "List all servers")
    public ResponseEntity<List<Server>> getAllServers() {
        return ResponseEntity.ok(serverService.getAllServers());
    }

    @PutMapping("/{id}/rename")
    @Operation(summary = "Rename a server")
    public ResponseEntity<Server> renameServer(@PathVariable Long id, @RequestParam String newName) {
        return ResponseEntity.ok(serverService.renameServer(id, newName));
    }

    @GetMapping("/{id}/status")
    @Operation(summary = "Get server status")
    public ResponseEntity<Boolean> getServerStatus(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.getServerStatus(id));
    }

    @PostMapping("/{id}/start")
    @Operation(summary = "Start a server")
    public ResponseEntity<Server> startServer(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.startServer(id));
    }

    @PostMapping("/{id}/stop")
    @Operation(summary = "Stop a server")
    public ResponseEntity<Server> stopServer(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.stopServer(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a server")
    public ResponseEntity<Void> deleteServer(@PathVariable Long id) {
        serverService.deleteServer(id);
        return ResponseEntity.ok().build();
    }
}