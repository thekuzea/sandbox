package com.thekuzea.sandbox.quartz.config;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import lombok.RequiredArgsConstructor;
import org.quartz.CronTrigger;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SimpleTrigger;

import com.thekuzea.sandbox.quartz.job.BillingJobListener;
import com.thekuzea.sandbox.quartz.engine.QuartzUtils;
import com.thekuzea.sandbox.quartz.job.BillingReconciliationJob;
import com.thekuzea.sandbox.quartz.support.PropertiesUtils;

import static org.quartz.impl.matchers.GroupMatcher.jobGroupEquals;

import static com.thekuzea.sandbox.quartz.engine.QuartzGroup.BILLING_GROUP_NAME;
import static com.thekuzea.sandbox.quartz.engine.QuartzUtils.createCronTrigger;
import static com.thekuzea.sandbox.quartz.engine.QuartzUtils.createJob;
import static com.thekuzea.sandbox.quartz.engine.QuartzUtils.createSimpleTrigger;

@RequiredArgsConstructor
public class QuartzConfig {

    private final Properties properties;

    public void initBillingScheduler() throws SchedulerException {
        final Scheduler billingScheduler = QuartzUtils.createScheduler("billing-quartz.properties");

        billingScheduler.start();
        billingScheduler.getListenerManager().addJobListener(new BillingJobListener(), jobGroupEquals(BILLING_GROUP_NAME));

        initBillingJobs(billingScheduler);
    }

    private void initBillingJobs(final Scheduler scheduler) throws SchedulerException {
        final Map<String, Object> jobMap = new HashMap<>();

        final String filePath = PropertiesUtils.getStringProperty(properties, "billing.job.file-path");
        jobMap.put(BillingReconciliationJob.FILE_PATH_PARAM_NAME, filePath);

        final int batchSize = PropertiesUtils.getIntegerProperty(properties, "billing.job.batch-size");
        jobMap.put(BillingReconciliationJob.BATCH_SIZE_PARAM_NAME, batchSize);

        defineSimpleTriggerJob(jobMap, scheduler);
        defineCronTriggerJob(jobMap, scheduler);
    }

    private void defineSimpleTriggerJob(final Map<String, Object> jobMap, final Scheduler scheduler) throws SchedulerException {
        jobMap.put(BillingReconciliationJob.SOURCE_SYSTEM_PARAM_NAME, "Simple Trigger System");
        final JobDetail simpleTriggerJob = createJob(BillingReconciliationJob.class, BILLING_GROUP_NAME, jobMap);

        final int repeatCount = PropertiesUtils.getIntegerProperty(properties, "billing.job.trigger.repeat-count");
        final int repeatInterval = PropertiesUtils.getIntegerProperty(properties, "billing.job.trigger.repeat-interval");
        final int scheduleDelay = PropertiesUtils.getIntegerProperty(properties, "billing.job.trigger.start-delay");

        final SimpleTrigger simpleTrigger = createSimpleTrigger(simpleTriggerJob, repeatCount, repeatInterval, scheduleDelay);
        scheduler.scheduleJob(simpleTriggerJob, simpleTrigger);
    }

    private void defineCronTriggerJob(final Map<String, Object> jobMap, final Scheduler scheduler) throws SchedulerException {
        jobMap.put(BillingReconciliationJob.SOURCE_SYSTEM_PARAM_NAME, "CRON Trigger System");
        final JobDetail cronTriggerJob = createJob(BillingReconciliationJob.class, BILLING_GROUP_NAME, jobMap);

        final String cronExpression = PropertiesUtils.getStringProperty(properties, "billing.job.trigger.cron-expression");
        final CronTrigger cronTrigger = createCronTrigger(cronTriggerJob, cronExpression);
        scheduler.scheduleJob(cronTriggerJob, cronTrigger);
    }
}
