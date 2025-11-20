package com.tp1.tp1;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.tp1.tp1.service.ServerService;
import com.tp1.server.AddServerRequest;
import com.tp1.server.AddServerResponse;
import com.tp1.server.GetAllServersRequest;
import com.tp1.server.GetAllServersResponse;
import com.tp1.server.Server;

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

        var created = serverService.addServer(dto);

        AddServerResponse response = new AddServerResponse();
        response.setMessage("Server created successfully");

        Server serverSoap = new Server();
        serverSoap.setId(created.getBody().getId());
        serverSoap.setName(created.getBody().getName());
        serverSoap.setIpAddress(created.getBody().getIpAdress());
        serverSoap.setStatus(created.getBody().isStatus());

        response.setServer(serverSoap);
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
            server.setStatus(s.isStatus());
            response.getServers().add(server);
        });

        return response;
    }
}
