package com.renan_cavalcante.database_backup.scheduler;

import com.renan_cavalcante.database_backup.domain.entity.Banco;
import com.renan_cavalcante.database_backup.domain.entity.Servidor;
import com.renan_cavalcante.database_backup.scheduler.job.BackupJob;
import com.renan_cavalcante.database_backup.utils.QuartzUtil;
import org.quartz.*;
import org.springframework.stereotype.Service;

@Service
public class BancoSchedulerService {

    private final Scheduler scheduler;

    public BancoSchedulerService(Scheduler scheduler) {
        this.scheduler = scheduler;
    }

    public void scheduleBancoJob(Banco banco) throws SchedulerException {
        Servidor serv = banco.getServidor();

        String cron = QuartzUtil.getCronExpression(banco);
        String grupo = "servidor-" + serv.getId();

        JobDetail jobDetail = JobBuilder.newJob(BackupJob.class)
                .withIdentity("job-" + banco.getId(), grupo)
                .usingJobData("servidorNome", serv.getNome())
                .usingJobData("servidorIp", serv.getHost())
                .usingJobData("usuario", serv.getUsuario())
                .usingJobData("senha", serv.getSenha())
                .usingJobData("bancoNome", banco.getNome())
                .build();

        Trigger trigger = TriggerBuilder.newTrigger()
                .withIdentity("trigger-" + banco.getId(), grupo)
                .withSchedule(CronScheduleBuilder.cronSchedule(cron))
                .forJob(jobDetail)
                .build();

        removeTriggerKey(trigger.getKey());
        removeJob(jobDetail.getKey());

        scheduler.scheduleJob(jobDetail, trigger);
    }

    public void removeBancoJob(Banco banco) throws SchedulerException {

        JobKey jobKey = getJobKey(banco);
        TriggerKey triggerKey = getTriggerKey(banco);
        removeTriggerKey(triggerKey);
        removeJob(jobKey);
    }

    private void removeJob(JobKey jobKey) throws SchedulerException {
        if (scheduler.checkExists(jobKey)) {
            scheduler.deleteJob(jobKey);
        }
    }

    private void removeTriggerKey (TriggerKey triggerKey) throws SchedulerException {
        if (scheduler.checkExists(triggerKey)) {
            scheduler.unscheduleJob(triggerKey);
        }
    }

    private TriggerKey getTriggerKey(Banco banco){
        return new TriggerKey("trigger-" + banco.getId(), "servidor-" + banco.getServidor().getId());
    }

    private JobKey getJobKey(Banco banco){
        return new JobKey("job-" + banco.getId(), "servidor-" + banco.getServidor().getId());
    }

}
