package com.renan_cavalcante.database_backup.domain.entity;

import com.renan_cavalcante.database_backup.domain.enums.TipoArmazenamento;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "configuracao_armazenamento")
public class ConfiguracaoArmazenamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "credencial_id", nullable = false)
    private CredenciaisArmazenamento credenciais;

    @ManyToOne
    @JoinColumn(name = "banco_id", nullable = false)
    private Banco banco;  // cada configuração pertence a um banco


    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_armazenamento", nullable = false)
    private TipoArmazenamento tipoArmazenamento; // LOCAL, SFTP, CLOUD

    @Column(name = "caminho_local")
    private String caminhoLocal;
}
