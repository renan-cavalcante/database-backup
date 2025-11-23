package com.renan_cavalcante.database_backup.scheduler.job;

import com.renan_cavalcante.database_backup.service.backup.BackupService;
import org.quartz.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

@DisallowConcurrentExecution
public class BackupJob implements Job {

    private static final Logger logger = LoggerFactory.getLogger(BackupJob.class);


    private final BackupService backupService;

    public BackupJob(BackupService backupService) {
        this.backupService = backupService;
    }

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        try {
            JobDataMap data = context.getMergedJobDataMap();

            Long bancoId = data.getLong("bancoId");
            String bancoNome = data.getString("bancoNome");
            String servidorNome = data.getString("servidorNome");
            String servidorIp = data.getString("servidorIp");

            logger.info(" INICIANDO BACKUP: {} | Servidor: {} ({})",
                    bancoNome, servidorNome, servidorIp);

            // Agora o backup inteiro fica dentro do serviço
            backupService.executarBackup(bancoId);

            logger.info("✅ BACKUP CONCLUÍDO: {}", bancoNome);

        } catch (Exception e) {
            logger.error("❌ ERRO NO BACKUP", e);
            throw new JobExecutionException(e);
        }
    }
}
