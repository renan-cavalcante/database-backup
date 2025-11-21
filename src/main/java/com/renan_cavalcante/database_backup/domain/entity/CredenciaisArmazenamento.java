package com.renan_cavalcante.database_backup.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name="credenciais_armazenamento")
public class CredenciaisArmazenamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "host", length = 100, nullable = false)
    private String host;

    @Column(name = "porta", nullable = false)
    private Integer porta;

    @Column(name = "usuario", length = 80, nullable = false)
    private String usuario;

    @Column(name = "senha", length = 255, nullable = false)
    private String senha;
}
