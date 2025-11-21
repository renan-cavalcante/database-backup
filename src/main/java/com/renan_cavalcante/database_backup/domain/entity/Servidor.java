package com.renan_cavalcante.database_backup.domain.entity;

import com.renan_cavalcante.database_backup.domain.enums.TipoBd;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "servidor")
public class Servidor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 80, nullable = false)
    private String nome;

    @Column(name = "host", length = 100, nullable = false)
    private String host;

    @Column(name = "porta", nullable = false)
    private Short porta;  // smallint no PostgreSQL

    @Column(name = "usuario", length = 80, nullable = false)
    private String usuario;

    @Column(name = "senha", length = 255, nullable = false)
    private String senha;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_bd", nullable = false)
    private TipoBd tipoBd;  // enum

}
