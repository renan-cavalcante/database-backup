package com.renan_cavalcante.database_backup.service.backup;

import com.renan_cavalcante.database_backup.domain.entity.Banco;
import com.renan_cavalcante.database_backup.repository.BancoRepository;
import com.renan_cavalcante.database_backup.service.backup.provider.BackupProvider;
import com.renan_cavalcante.database_backup.service.backup.provider.BackupProviderFactory;
import com.renan_cavalcante.database_backup.service.remote.SSHService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;

@AllArgsConstructor
@Service
public class BackupService {
    private final BackupProviderFactory factory;
    private final SSHService sshService;
    private final BancoRepository bancoRepository;


    public void executarBackup(Long bancoId) {

        try {
            // pega banco do BD
            Banco banco = bancoRepository.findById(bancoId)
                    .orElseThrow(() -> new RuntimeException("Banco não encontrado: " + bancoId));
            BackupProvider provider = factory.get(banco.getTipoBancoBackup());
            sshService.execute(banco.getServidor(), provider.comandoGeraBackup(banco));
            provider.comandoVerificaIntegridade();
            sshService.download(banco.getServidor(), "ba","aa");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }



}
