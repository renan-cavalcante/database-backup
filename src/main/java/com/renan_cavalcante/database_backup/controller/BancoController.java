package com.renan_cavalcante.database_backup.controller;

import com.renan_cavalcante.database_backup.domain.dto.BancoDTO;
import com.renan_cavalcante.database_backup.domain.dto.BancoResponseDTO;
import com.renan_cavalcante.database_backup.domain.entity.Banco;
import com.renan_cavalcante.database_backup.domain.entity.Servidor;
import com.renan_cavalcante.database_backup.mapper.BancoMapper;
import com.renan_cavalcante.database_backup.repository.BancoRepository;
import com.renan_cavalcante.database_backup.repository.ServidorRepository;
import com.renan_cavalcante.database_backup.scheduler.BancoSchedulerService;
import org.quartz.SchedulerException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bancos")
public class BancoController {

    private final BancoRepository bancoRepo;
    private final BancoMapper bancoMapper;
    private final ServidorRepository servidorRepo;
    private final BancoSchedulerService schedulerService;

    public BancoController(BancoRepository bancoRepo, BancoMapper bancoMapper, ServidorRepository servidorRepo,BancoSchedulerService schedulerService) {
        this.bancoRepo = bancoRepo;
        this.bancoMapper = bancoMapper;
        this.servidorRepo = servidorRepo;
        this.schedulerService = schedulerService;
    }

    @GetMapping
    public List<BancoResponseDTO> listarTodos() {
        return bancoRepo.findAll()
                .stream()
                .map(bancoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BancoResponseDTO> buscarPorId(@PathVariable Long id) {
        return bancoRepo.findById(id)
                .map(bancoMapper::toResponseDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<BancoResponseDTO> criar(@RequestBody BancoDTO dto) {
        Banco banco = bancoMapper.toEntity(dto);
        Banco salvo = bancoRepo.save(banco);
        try {

            schedulerService.scheduleBancoJob(banco); // atualiza job
        } catch (SchedulerException e) {
            throw new RuntimeException(e);
        }
        return ResponseEntity.ok(bancoMapper.toResponseDTO(salvo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BancoResponseDTO> atualizar(@PathVariable Long id, @RequestBody BancoDTO dto) {
        return bancoRepo.findById(id)
                .map(banco -> {
                    banco.setNome(dto.getNome());
                    banco.setTipoBackup(dto.getTipoBackup());
                    banco.setHorarioBackup(dto.getHorarioBackup());
                    banco.setDiasBackup(dto.getDiasBackup());
                    // Buscar servidor pelo ID
                    if (dto.getServidorId() != null) {
                        Servidor servidor = servidorRepo.findById(dto.getServidorId())
                                .orElseThrow(() -> new IllegalArgumentException("Servidor não encontrado"));
                        banco.setServidor(servidor);
                    }
                    bancoRepo.save(banco);
                    try {

                        schedulerService.scheduleBancoJob(banco); // atualiza job
                    } catch (SchedulerException e) {
                        throw new RuntimeException(e);
                    }
                    return ResponseEntity.ok(bancoMapper.toResponseDTO(banco));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        var banco = bancoRepo.findById(id)
                .orElse(null);

        if (banco == null) {
            return ResponseEntity.notFound().build();
        }

        try {
            schedulerService.removeBancoJob(banco);
        } catch (SchedulerException e) {
            throw new RuntimeException(e);
        }

        bancoRepo.delete(banco);

        return ResponseEntity.noContent().build();
    }

}
