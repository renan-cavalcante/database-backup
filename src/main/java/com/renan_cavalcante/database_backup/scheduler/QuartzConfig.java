package com.renan_cavalcante.database_backup.scheduler;

import com.renan_cavalcante.database_backup.domain.entity.Banco;
import com.renan_cavalcante.database_backup.domain.entity.Servidor;
import com.renan_cavalcante.database_backup.repository.BancoRepository;
import com.renan_cavalcante.database_backup.repository.ServidorRepository;
import com.renan_cavalcante.database_backup.scheduler.job.BackupJob;
import com.renan_cavalcante.database_backup.utils.QuartzUtil;
import lombok.AllArgsConstructor;
import org.quartz.*;
import org.quartz.spi.TriggerFiredBundle;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.quartz.SpringBeanJobFactory;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;

import javax.sql.DataSource;
import java.util.List;

@AllArgsConstructor
@Configuration
public class QuartzConfig {

    private final ServidorRepository servidorRepo;
    private final BancoRepository bancoRepo;
    private final Scheduler scheduler;
    private final BancoSchedulerService bancoSchedulerService;


    public static class AutowiringSpringBeanJobFactory extends SpringBeanJobFactory {

        private final AutowireCapableBeanFactory beanFactory;

        public AutowiringSpringBeanJobFactory(AutowireCapableBeanFactory beanFactory) {
            this.beanFactory = beanFactory;
        }

        @Override
        protected Object createJobInstance(TriggerFiredBundle bundle) throws Exception {
            Object job = super.createJobInstance(bundle);
            beanFactory.autowireBean(job); // habilita @Service dentro do Job
            return job;
        }
    }

    @Bean
    public SpringBeanJobFactory jobFactory(ApplicationContext context) {
        return new AutowiringSpringBeanJobFactory(context.getAutowireCapableBeanFactory());
    }

    @Bean
    public SchedulerFactoryBean schedulerFactoryBean(
            DataSource dataSource,
            SpringBeanJobFactory jobFactory
    ) {
        SchedulerFactoryBean factory = new SchedulerFactoryBean();
        factory.setJobFactory(jobFactory);
        factory.setDataSource(dataSource);
        factory.setOverwriteExistingJobs(true); // sempre substitui job/trigger
        return factory;
    }


    @EventListener(ApplicationReadyEvent.class)
    public void initQuartz() throws SchedulerException {

        if (!scheduler.isStarted()) {
            scheduler.start();
        }

        scheduleAllBackups();
    }

    private void scheduleAllBackups() throws SchedulerException {

        List<Servidor> servidores = servidorRepo.findAll();

        for (Servidor serv : servidores) {
            List<Banco> bancos = bancoRepo.findByServidorId(serv.getId());

            for (Banco banco : bancos) {
                bancoSchedulerService.scheduleBancoJob(banco);
            }
        }
    }
}
