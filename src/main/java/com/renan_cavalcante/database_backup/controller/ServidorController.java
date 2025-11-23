package com.renan_cavalcante.database_backup.controller;

import com.renan_cavalcante.database_backup.domain.dto.ServidorDTO;
import com.renan_cavalcante.database_backup.domain.dto.ServidorResponseDTO;
import com.renan_cavalcante.database_backup.domain.entity.Servidor;
import com.renan_cavalcante.database_backup.mapper.ServidorMapper;
import com.renan_cavalcante.database_backup.repository.ServidorRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/servidores")
public class ServidorController {

    private final ServidorRepository servidorRepo;
    private final ServidorMapper servidorMapper;

    public ServidorController(ServidorRepository servidorRepo, ServidorMapper servidorMapper) {
        this.servidorRepo = servidorRepo;
        this.servidorMapper = servidorMapper;
    }

    @GetMapping
    public List<ServidorResponseDTO> listarTodos() {
        return servidorRepo.findAll()
                .stream()
                .map(servidorMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServidorResponseDTO> buscarPorId(@PathVariable Long id) {
        return servidorRepo.findById(id)
                .map(servidorMapper::toResponseDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ServidorResponseDTO> criar(@RequestBody ServidorDTO dto) {
        Servidor servidor = servidorMapper.toEntity(dto);
        Servidor salvo = servidorRepo.save(servidor);
        return ResponseEntity.ok(servidorMapper.toResponseDTO(salvo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServidorResponseDTO> atualizar(@PathVariable Long id, @RequestBody ServidorDTO dto) {
        return servidorRepo.findById(id)
                .map(servidor -> {
                    servidor.setNome(dto.getNome());
                    servidor.setHost(dto.getHost());
                    servidor.setPorta(dto.getPorta());
                    servidor.setUsuario(dto.getUsuario());
                    servidor.setSenha(dto.getSenha());
                    servidor.setTipoBd(dto.getTipoBd());
                    servidorRepo.save(servidor);
                    return ResponseEntity.ok(servidorMapper.toResponseDTO(servidor));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (servidorRepo.existsById(id)) {
            servidorRepo.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
