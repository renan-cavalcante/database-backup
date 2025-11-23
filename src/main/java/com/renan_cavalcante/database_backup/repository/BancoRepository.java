package com.renan_cavalcante.database_backup.repository;

import com.renan_cavalcante.database_backup.domain.entity.Banco;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BancoRepository extends JpaRepository<Banco, Long> {
    List<Banco> findByServidorId(Long idServidor);
}