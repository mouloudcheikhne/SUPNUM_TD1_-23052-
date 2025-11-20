package com.tp1.tp1.model;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Server {
    @Id 
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    private String name;
    private String ipAdress ;
    private Boolean status;
    
}
