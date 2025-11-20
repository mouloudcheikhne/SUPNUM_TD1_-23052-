package com.tp1.tp1;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.tp1.tp1.service.ServerService;
import com.tp1.soap.AddServerRequest;
import com.tp1.soap.AddServerResponse;
import com.tp1.soap.GetAllServersRequest;
import com.tp1.soap.GetAllServersResponse;
import com.tp1.soap.Server;
import com.tp1.soap.UpdateServerRequest;
import com.tp1.soap.UpdateServerResponse;
import com.tp1.soap.DeleteServerRequest;
import com.tp1.soap.DeleteServerResponse;
import com.tp1.soap.StartServerRequest;
import com.tp1.soap.StartServerResponse;
import com.tp1.soap.StopServerRequest;
import com.tp1.soap.StopServerResponse;

@Endpoint
public class ServerEndpoint {

    private static final String NAMESPACE = "http://tp1.com/server";

    private final ServerService serverService;

    public ServerEndpoint(ServerService serverService) {
        this.serverService = serverService;
    }

    // ===== CREATE SERVER =====
    @PayloadRoot(namespace = NAMESPACE, localPart = "AddServerRequest")
    @ResponsePayload
    public AddServerResponse addServer(@RequestPayload AddServerRequest request) {

        var dto = new com.tp1.tp1.DTO.AddServerDto(
                request.getName(),
                request.getIpAddress()
        );

        var responseEntity = serverService.addServer(dto);

        AddServerResponse response = new AddServerResponse();
        
        // Vérifier si la création a réussi
        if (responseEntity.getStatusCode().is2xxSuccessful() && responseEntity.getBody() != null) {
            com.tp1.tp1.model.Server server = (com.tp1.tp1.model.Server) responseEntity.getBody();
            
            Server serverSoap = new Server();
            serverSoap.setId(server.getId());
            serverSoap.setName(server.getName());
            serverSoap.setIpAddress(server.getIpAdress());
            serverSoap.setStatus(server.getStatus());

            response.setServer(serverSoap);
            response.setMessage("Server created successfully");
        } else {
            // En cas d'erreur (ex: IP dupliquée)
            response.setMessage("Failed to create server: " + 
                (responseEntity.getBody() instanceof java.util.Map ? 
                 ((java.util.Map<?, ?>) responseEntity.getBody()).get("message") : "Unknown error"));
            response.setServer(null);
        }

        return response;
    }

    // ===== GET ALL =====
    @PayloadRoot(namespace = NAMESPACE, localPart = "GetAllServersRequest")
    @ResponsePayload
    public GetAllServersResponse getAll(@RequestPayload GetAllServersRequest request) {

        var list = serverService.getall();
        GetAllServersResponse response = new GetAllServersResponse();

        list.forEach(s -> {
            Server server = new Server();
            server.setId(s.getId());
            server.setName(s.getName());
            server.setIpAddress(s.getIpAdress());
            server.setStatus(s.getStatus() != null ? s.getStatus() : false);
            response.getServers().add(server);
        });

        return response;
    }

    // ===== UPDATE SERVER =====
    @PayloadRoot(namespace = NAMESPACE, localPart = "UpdateServerRequest")
    @ResponsePayload
    public UpdateServerResponse updateServer(@RequestPayload UpdateServerRequest request) {

        UpdateServerResponse response = new UpdateServerResponse();
        
        var dto = new com.tp1.tp1.DTO.UpdateServerDto();
        dto.setName(request.getName());
        dto.setIpAdress(request.getIpAddress());

        var result = serverService.updateServer(request.getId(), dto);

        if ("server updated succes".equals(result)) {
            // Récupérer le serveur mis à jour depuis la base
            var serverOptional = serverService.getall().stream()
                .filter(s -> s.getId().equals(request.getId()))
                .findFirst();

            if (serverOptional.isPresent()) {
                com.tp1.tp1.model.Server updatedServer = serverOptional.get();
                Server serverSoap = new Server();
                serverSoap.setId(updatedServer.getId());
                serverSoap.setName(updatedServer.getName());
                serverSoap.setIpAddress(updatedServer.getIpAdress());
                serverSoap.setStatus(updatedServer.getStatus() != null ? updatedServer.getStatus() : false);
                
                response.setServer(serverSoap);
                response.setMessage("Server updated successfully");
            } else {
                response.setMessage("Server not found after update");
                response.setServer(null);
            }
        } else {
            response.setMessage("Failed to update server: " + result);
            response.setServer(null);
        }

        return response;
    }

    // ===== DELETE SERVER =====
    @PayloadRoot(namespace = NAMESPACE, localPart = "DeleteServerRequest")
    @ResponsePayload
    public DeleteServerResponse deleteServer(@RequestPayload DeleteServerRequest request) {

        DeleteServerResponse response = new DeleteServerResponse();
        
        var result = serverService.deleteServer(request.getId());
        response.setMessage(result);

        return response;
    }

    // ===== START SERVER =====
    @PayloadRoot(namespace = NAMESPACE, localPart = "StartServerRequest")
    @ResponsePayload
    public StartServerResponse startServer(@RequestPayload StartServerRequest request) {

        StartServerResponse response = new StartServerResponse();
        
        var result = serverService.demareServer(request.getId());

        if ("server demare  avec succes".equals(result)) {
            // Récupérer le serveur depuis la base
            var serverOptional = serverService.getall().stream()
                .filter(s -> s.getId().equals(request.getId()))
                .findFirst();

            if (serverOptional.isPresent()) {
                com.tp1.tp1.model.Server startedServer = serverOptional.get();
                Server serverSoap = new Server();
                serverSoap.setId(startedServer.getId());
                serverSoap.setName(startedServer.getName());
                serverSoap.setIpAddress(startedServer.getIpAdress());
                serverSoap.setStatus(true);
                
                response.setServer(serverSoap);
                response.setMessage(result);
            } else {
                response.setMessage("Server not found after start");
                response.setServer(null);
            }
        } else {
            response.setMessage("Failed to start server: " + result);
            response.setServer(null);
        }

        return response;
    }

    // ===== STOP SERVER =====
    @PayloadRoot(namespace = NAMESPACE, localPart = "StopServerRequest")
    @ResponsePayload
    public StopServerResponse stopServer(@RequestPayload StopServerRequest request) {

        StopServerResponse response = new StopServerResponse();
        
        var result = serverService.arateServer(request.getId());

        if ("server arrate  avec succes".equals(result)) {
            // Récupérer le serveur depuis la base
            var serverOptional = serverService.getall().stream()
                .filter(s -> s.getId().equals(request.getId()))
                .findFirst();

            if (serverOptional.isPresent()) {
                com.tp1.tp1.model.Server stoppedServer = serverOptional.get();
                Server serverSoap = new Server();
                serverSoap.setId(stoppedServer.getId());
                serverSoap.setName(stoppedServer.getName());
                serverSoap.setIpAddress(stoppedServer.getIpAdress());
                serverSoap.setStatus(false);
                
                response.setServer(serverSoap);
                response.setMessage(result);
            } else {
                response.setMessage("Server not found after stop");
                response.setServer(null);
            }
        } else {
            response.setMessage("Failed to stop server: " + result);
            response.setServer(null);
        }

        return response;
    }
}
