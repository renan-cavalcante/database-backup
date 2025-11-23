package com.renan_cavalcante.database_backup.utils;

import com.renan_cavalcante.database_backup.domain.entity.Banco;
import org.quartz.CronScheduleBuilder;

public class QuartzUtil {

    // Retorna a expressão cron do Quartz para o banco
    public static String getCronExpression(Banco banco) {
        String[] parts = banco.getHorarioBackup().toString().split(":");
        if (parts.length < 2) {
            throw new IllegalArgumentException("Horário inválido: " + banco.getHorarioBackup());
        }
        String horas = parts[0];
        String minutos = parts[1];

        // Quartz: segundos min hora diaDoMes mes diaDaSemana
        // ? no diaDoMes porque vamos usar dias da semana
        return String.format("0 %s %s * * ?", minutos, horas);
        //return String.format("0 %s %s ? * %s", minutos, horas, banco.getDiasBackup());
    }


}
