package com.thekuzea.sandbox.quartz.job;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.quartz.DisallowConcurrentExecution;
import org.quartz.Job;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.PersistJobDataAfterExecution;

import com.thekuzea.sandbox.quartz.service.BillingService;

@Slf4j
@RequiredArgsConstructor
@DisallowConcurrentExecution
@PersistJobDataAfterExecution
public class BillingReconciliationJob implements Job {

    public static final String FILE_PATH_PARAM_NAME = "filePath";

    public static final String SOURCE_SYSTEM_PARAM_NAME = "sourceSystem";

    public static final String BATCH_SIZE_PARAM_NAME = "batchSize";

    private final BillingService billingService;

    @Override
    public void execute(final JobExecutionContext jobExecutionContext) {
        final JobDataMap jobDataMap = jobExecutionContext.getJobDetail().getJobDataMap();

        final String filePath = jobDataMap.getString(FILE_PATH_PARAM_NAME);
        final String sourceSystem = jobDataMap.getString(SOURCE_SYSTEM_PARAM_NAME);
        final int batchSize = jobDataMap.getInt(BATCH_SIZE_PARAM_NAME);

        log.info(
                "Executing job at fire time: {}, next fire time: {}, trigger name: {}",
                jobExecutionContext.getFireTime(),
                jobExecutionContext.getNextFireTime(),
                jobExecutionContext.getTrigger().getKey().getName()
        );

        billingService.reconcile(filePath, sourceSystem, batchSize);
    }
}
