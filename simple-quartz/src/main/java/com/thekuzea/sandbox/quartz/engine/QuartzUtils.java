package com.thekuzea.sandbox.quartz.engine;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Map;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.quartz.CronScheduleBuilder;
import org.quartz.CronTrigger;
import org.quartz.Job;
import org.quartz.JobBuilder;
import org.quartz.JobDataMap;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SchedulerFactory;
import org.quartz.SimpleScheduleBuilder;
import org.quartz.SimpleTrigger;
import org.quartz.TriggerBuilder;
import org.quartz.impl.StdSchedulerFactory;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class QuartzUtils {

    public static Scheduler createScheduler(final String quartzPropertiesPath) {
        try {
            final SchedulerFactory schedulerFactory = new StdSchedulerFactory(quartzPropertiesPath);
            return schedulerFactory.getScheduler();
        } catch (SchedulerException e) {
            throw new IllegalStateException("Unable to create scheduler", e);
        }
    }

    public static JobDetail createJob(final Class<? extends Job> jobClass,
                                      final String groupName,
                                      final Map<String, Object> jobData) {

        final OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
        final String jobName = String.format("%s-%s", jobClass.getSimpleName(), now.toInstant().toEpochMilli());

        return JobBuilder.newJob(jobClass)
                .withIdentity(jobName, groupName)
                .setJobData(new JobDataMap(jobData))
                .build();
    }

    public static CronTrigger createCronTrigger(final JobDetail jobDetail, final String cronExpression) {
        final String triggerName = jobDetail.getKey().getName();
        final String triggerGroupName = jobDetail.getKey().getGroup();

        final CronScheduleBuilder scheduleBuilder = CronScheduleBuilder.cronSchedule(cronExpression);

        return TriggerBuilder.newTrigger()
                .withIdentity(triggerName, triggerGroupName)
                .withSchedule(scheduleBuilder)
                .build();
    }

    public static SimpleTrigger createSimpleTrigger(final JobDetail jobDetail,
                                                    final int repeatCount,
                                                    final int repeatIntervalMillis,
                                                    final int delay) {

        final String triggerName = jobDetail.getKey().getName();
        final String triggerGroupName = jobDetail.getKey().getGroup();

        final OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
        final Instant startTime = now.plusSeconds(delay).toInstant();

        final SimpleScheduleBuilder scheduleBuilder = SimpleScheduleBuilder.simpleSchedule()
                .withIntervalInMilliseconds(repeatIntervalMillis)
                .withRepeatCount(repeatCount);

        return TriggerBuilder.newTrigger()
                .withIdentity(triggerName, triggerGroupName)
                .startAt(startTime)
                .withSchedule(scheduleBuilder)
                .build();
    }
}
