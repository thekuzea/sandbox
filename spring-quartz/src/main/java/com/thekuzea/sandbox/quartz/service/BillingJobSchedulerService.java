package com.thekuzea.sandbox.quartz.service;

import org.quartz.SchedulerException;

public interface BillingJobSchedulerService {

    void scheduleJobs() throws SchedulerException;
}
