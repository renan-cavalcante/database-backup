package com.renan_cavalcante.database_backup.repository;

import com.renan_cavalcante.database_backup.domain.entity.Servidor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServidorRepository extends JpaRepository<Servidor, Long> {}