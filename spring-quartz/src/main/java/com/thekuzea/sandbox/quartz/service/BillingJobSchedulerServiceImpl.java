package com.thekuzea.sandbox.quartz.service;

import java.util.HashMap;
import java.util.Map;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.quartz.CronTrigger;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SimpleTrigger;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.thekuzea.sandbox.quartz.config.properties.BillingJobProperties;
import com.thekuzea.sandbox.quartz.job.BillingReconciliationJob;

import static com.thekuzea.sandbox.quartz.engine.QuartzGroup.BILLING_GROUP_NAME;
import static com.thekuzea.sandbox.quartz.engine.QuartzUtils.createCronTrigger;
import static com.thekuzea.sandbox.quartz.engine.QuartzUtils.createJob;
import static com.thekuzea.sandbox.quartz.engine.QuartzUtils.createSimpleTrigger;

@Slf4j
@Service
@RequiredArgsConstructor
public class BillingJobSchedulerServiceImpl implements BillingJobSchedulerService {

    @Qualifier("billingScheduler")
    private final Scheduler billingScheduler;

    private final BillingJobProperties billingJobProperties;

    @Override
    @PostConstruct
    public void scheduleJobs() throws SchedulerException {
        final Map<String, Object> jobMap = new HashMap<>();

        final String filePath = billingJobProperties.getFilePath();
        jobMap.put(BillingReconciliationJob.FILE_PATH_PARAM_NAME, filePath);

        final int batchSize = billingJobProperties.getBatchSize();
        jobMap.put(BillingReconciliationJob.BATCH_SIZE_PARAM_NAME, batchSize);

        defineSimpleTriggerJob(jobMap);
        defineCronTriggerJob(jobMap);
    }

    private void defineSimpleTriggerJob(final Map<String, Object> jobMap) throws SchedulerException {
        jobMap.put(BillingReconciliationJob.SOURCE_SYSTEM_PARAM_NAME, "Simple Trigger System");
        final JobDetail simpleTriggerJob = createJob(BillingReconciliationJob.class, BILLING_GROUP_NAME, jobMap);

        final BillingJobProperties.Trigger billingJobPropertiesTrigger = billingJobProperties.getTrigger();
        final int repeatCount = billingJobPropertiesTrigger.getRepeatCount();
        final int repeatIntervalMillis = billingJobPropertiesTrigger.getRepeatIntervalMillis();
        final int scheduleDelay = billingJobPropertiesTrigger.getStartDelay();

        final SimpleTrigger simpleTrigger = createSimpleTrigger(simpleTriggerJob, repeatCount, repeatIntervalMillis, scheduleDelay);
        billingScheduler.scheduleJob(simpleTriggerJob, simpleTrigger);
    }

    private void defineCronTriggerJob(final Map<String, Object> jobMap) throws SchedulerException {
        jobMap.put(BillingReconciliationJob.SOURCE_SYSTEM_PARAM_NAME, "CRON Trigger System");
        final JobDetail cronTriggerJob = createJob(BillingReconciliationJob.class, BILLING_GROUP_NAME, jobMap);

        final String cronExpression = billingJobProperties.getTrigger().getCronExpression();
        final CronTrigger cronTrigger = createCronTrigger(cronTriggerJob, cronExpression);
        billingScheduler.scheduleJob(cronTriggerJob, cronTrigger);
    }
}
