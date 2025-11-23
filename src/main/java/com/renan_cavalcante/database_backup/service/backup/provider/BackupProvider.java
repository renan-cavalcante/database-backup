package com.renan_cavalcante.database_backup.service.backup.provider;

import com.renan_cavalcante.database_backup.domain.entity.Banco;

public interface BackupProvider {

    public String getTipo();
    public String comandoGeraBackup(Banco banco);
    public Boolean comandoVerificaIntegridade();

}
