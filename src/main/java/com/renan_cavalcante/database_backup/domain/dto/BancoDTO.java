package com.renan_cavalcante.database_backup.domain.dto;

import lombok.Getter;
import lombok.Setter;
import com.renan_cavalcante.database_backup.domain.enums.TipoBackup;
import jakarta.validation.constraints.*;
import java.time.LocalTime;

@Setter
@Getter
public class BancoDTO {

    private Long id;

    @NotNull
    private Long servidorId;

    @NotBlank
    @Size(max = 80)
    private String nome;

    @NotNull
    private TipoBackup tipoBackup;

    @NotNull
    private LocalTime horarioBackup;

    @NotBlank
    @Size(max = 16)
    private String diasBackup;

}