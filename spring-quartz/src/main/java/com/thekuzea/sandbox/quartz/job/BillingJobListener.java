package com.thekuzea.sandbox.quartz.job;

import lombok.extern.slf4j.Slf4j;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.JobListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class BillingJobListener implements JobListener {

    @Override
    public String getName() {
        return "BILLING_JOB_LISTENER";
    }

    @Override
    public void jobToBeExecuted(final JobExecutionContext jobExecutionContext) {
        log.debug("Job {} to be executed", jobExecutionContext.getJobDetail().getKey());
    }

    @Override
    public void jobExecutionVetoed(final JobExecutionContext jobExecutionContext) {
        log.debug("Job {} execution was vetoed", jobExecutionContext.getJobDetail().getKey());
    }

    @Override
    public void jobWasExecuted(final JobExecutionContext jobExecutionContext, final JobExecutionException e) {
        log.debug("Job {} was executed", jobExecutionContext.getJobDetail().getKey());
    }
}
