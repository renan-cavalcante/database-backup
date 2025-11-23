package com.renan_cavalcante.database_backup.domain.entity;

import com.renan_cavalcante.database_backup.domain.enums.TipoBackup;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "banco")
public class Banco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "servidor_id", nullable = false)
    private  Servidor servidor;

    @Column(name = "nome", length = 80, nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_backup", nullable = false)
    private TipoBackup tipoBackup;

    @Column(name = "horario_backup", nullable = false)
    private LocalTime horarioBackup;

    @Column(name = "dias_backup", length = 16, nullable = false)
    private String diasBackup;

    @OneToMany(mappedBy = "banco")
    private List<ConfiguracaoArmazenamento> configuracoes;

    public String getTipoBancoBackup() {
        return servidor.getTipoBd().name().toLowerCase()
                + "-" +
                tipoBackup.name().toLowerCase();
    }

}
