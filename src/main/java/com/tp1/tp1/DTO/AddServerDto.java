package com.tp1.tp1.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddServerDto {

    @NotBlank(message = "Le nom du serveur est obligatoire")
    private String name;

    @NotBlank(message = "L'adresse IP est obligatoire")
    private String ipAdress;

    // Constructeur par défaut requis pour JAXB
    public AddServerDto() {}

    public AddServerDto(String name, String ipAdress) {
        this.name = name;
        this.ipAdress = ipAdress;
    }
}