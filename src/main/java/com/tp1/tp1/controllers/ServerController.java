package com.tp1.tp1.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.tp1.tp1.DTO.AddServerDto;
import com.tp1.tp1.DTO.UpdateServerDto;
import com.tp1.tp1.model.Server;
import com.tp1.tp1.service.ServerService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
public class ServerController {

    @Autowired
    private ServerService serverService;

    @GetMapping("/")
    public String test() {
        return "spring api running";
    }

    @GetMapping("/server")
  public List<Server> getAllServer() {
        return serverService.getall();
    }


    @PostMapping("/server/add")
    public ResponseEntity<?> addServer(@RequestBody @Valid AddServerDto entity) {
        return serverService.addServer(entity);
    }

    @PutMapping("/server/update/{id}")
    public String updateServer(@PathVariable Long id, @RequestBody UpdateServerDto entity) {
        return serverService.updateServer(id, entity);
    }

    @GetMapping("/server/delete/{id}")
    public String deleteServer(@PathVariable Long id) {
        return serverService.deleteServer(id);
    }
     @GetMapping("/server/demare-server/{id}")
    public String demareServer(@PathVariable Long id) {
        return serverService.demareServer(id);
    }
     @GetMapping("/server/arrate-server/{id}")
    public String arrateServer(@PathVariable Long id) {
        return serverService.arateServer(id);
    }
}

