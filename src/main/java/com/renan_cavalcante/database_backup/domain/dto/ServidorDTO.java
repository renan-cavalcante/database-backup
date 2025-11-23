package com.renan_cavalcante.database_backup.domain.dto;

import com.renan_cavalcante.database_backup.domain.enums.TipoBd;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ServidorDTO {

    private Long id;

    @NotBlank
    @Size(max = 80)
    private String nome;

    @NotBlank
    @Size(max = 100)
    private String host;

    @NotNull
    private Short porta;

    @NotBlank
    @Size(max = 80)
    private String usuario;

    @NotBlank
    @Size(max = 255)
    private String senha;

    @NotNull
    private TipoBd tipoBd;

}
