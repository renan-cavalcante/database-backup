package com.renan_cavalcante.database_backup.domain.dto;

import com.renan_cavalcante.database_backup.domain.enums.TipoBackup;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
public class BancoResponseDTO {

    private Long id;
    private String nome;
    private TipoBackup tipoBackup;
    private LocalTime horarioBackup;
    private String diasBackup;

    // Informações do servidor (somente campos seguros)
    private Long servidorId;
    private String servidorNome;
    private String servidorHost;
}