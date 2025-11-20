package com.tp1.tp1.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateServerDto {

    private String name;
    
    private String ipAdress;

    // Constructeur par défaut requis
    public UpdateServerDto() {}

    public UpdateServerDto(String name, String ipAdress) {
        this.name = name;
        this.ipAdress = ipAdress;
    }
}