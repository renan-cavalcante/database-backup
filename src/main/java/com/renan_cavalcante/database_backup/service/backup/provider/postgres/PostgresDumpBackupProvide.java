package com.renan_cavalcante.database_backup.service.backup.provider.postgres;

import com.renan_cavalcante.database_backup.domain.entity.Banco;
import com.renan_cavalcante.database_backup.service.backup.provider.BackupProvider;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.File;

@Component
public class PostgresDumpBackupProvide  implements BackupProvider {

    @Override
    public String getTipo() {
        return "postgres-dump";
    }

    @Override
    public String comandoGeraBackup(Banco banco) {
       return String.format("pg_dump -h %s -p %s -U %s -F c -b -v -f /tmp/arquivo.backup %s",
               banco.getServidor().getHost(), banco.getServidor().getPorta(), banco.getServidor().getUsuario(), banco.getNome());
    }

    @Override
    public Boolean comandoVerificaIntegridade() {
        String dumpFile = "/tmp/arquivo.backup";

        File f = new File(dumpFile);
        if (!f.exists()) {
            throw new RuntimeException("Arquivo de backup não encontrado: " + dumpFile);
        }

        try {
            ProcessBuilder pb = new ProcessBuilder(
                    "pg_restore",
                    "--list",
                    dumpFile
            );

            pb.redirectErrorStream(true);
            Process process = pb.start();

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );

            String line;
            while ((line = br.readLine()) != null) {
                // Se quiser logar algo, fica aqui
            }

            int exit = process.waitFor();

            // 0 = OK, qualquer outro = corrompido
            return exit == 0;

        } catch (Exception e) {
            return false; // deu pau → inválido
        }
    }
}
