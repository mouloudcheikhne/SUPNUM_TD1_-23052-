package com.tp1.tp1.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.tp1.tp1.DTO.AddServerDto;
import com.tp1.tp1.DTO.UpdateServerDto;
import com.tp1.tp1.model.Server;
import com.tp1.tp1.repository.ServerRepositiry;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
@Service
public class ServerService {
    
    @Autowired
    private ServerRepositiry serverRepo;

    public List<Server> getall() {
        return serverRepo.findAll();
    }



public ResponseEntity<?> addServer(AddServerDto data) {
    Optional<Server> optionalServer = serverRepo.findByIpAdress(data.getIpAdress());

  if (optionalServer.isPresent()) {
    Map<String, String> response = new HashMap<>();
    response.put("message", "Cette IP est déjà utilisée par un autre serveur");

    return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(response);
}


    Server newServer = Server.builder()
            .name(data.getName())
            .ipAdress(data.getIpAdress())
            .status(false)
            .build();

    Server savedServer = serverRepo.save(newServer);
    return ResponseEntity.status(HttpStatus.CREATED).body(savedServer);
}

public String updateServer(Long id,UpdateServerDto data) {

    Optional<Server> optionalServer = serverRepo.findById(id);

    if (optionalServer.isPresent()) {
        Server foundServer = optionalServer.get();
        if(data.getName()!=null){

            foundServer.setName(data.getName());
        }
        if(data.getIpAdress()!=null){

            foundServer.setIpAdress(data.getIpAdress());
        }
        serverRepo.save(foundServer);
        return "server updated succes";
    }

    return "server not found";
}
public String deleteServer(Long id){
     Optional<Server> optionalServer = serverRepo.findById(id);
       if (optionalServer.isPresent()) {
        Server foundServer = optionalServer.get();
       serverRepo.delete(foundServer);
       return "server deleted";
       
    }
    return "server not found"; 
}

public String demareServer(Long id){
     
        Optional<Server> optionalServer = serverRepo.findById(id);
       if (optionalServer.isPresent()) {
        Server foundServer = optionalServer.get();
       foundServer.setStatus(true);
       serverRepo.save(foundServer);

       return "server demare  avec succes";
       
    }
    return "server no found"; 
}
public String arateServer(Long id){
     
        Optional<Server> optionalServer = serverRepo.findById(id);
       if (optionalServer.isPresent()) {
        Server foundServer = optionalServer.get();
       foundServer.setStatus(false);
       serverRepo.save(foundServer);

       return "server arrate  avec succes";
       
    }
    return "server no found"; 
}

}
   
