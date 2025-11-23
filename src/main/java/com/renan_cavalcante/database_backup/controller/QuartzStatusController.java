package com.renan_cavalcante.database_backup.controller;

import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.impl.matchers.GroupMatcher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class QuartzStatusController {

    @Autowired
    private Scheduler scheduler;

    @GetMapping("/quartz/status")
    public String getStatus() throws SchedulerException {
        return "Quartz rodando em MEMÓRIA - Jobs: " +
                scheduler.getJobKeys(GroupMatcher.anyGroup()).size();
    }
}