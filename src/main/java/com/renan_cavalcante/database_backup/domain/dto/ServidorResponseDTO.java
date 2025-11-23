package com.renan_cavalcante.database_backup.domain.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServidorResponseDTO {

    private Long id;
    private String nome;
    private String host;
    private Short porta;
    private String usuario;
    private String tipoBd; // pode ser string ou enum

}

