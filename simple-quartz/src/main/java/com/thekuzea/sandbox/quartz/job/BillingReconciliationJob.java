package com.thekuzea.sandbox.quartz.job;

import java.io.IOException;

import lombok.extern.slf4j.Slf4j;
import org.quartz.DisallowConcurrentExecution;
import org.quartz.Job;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.PersistJobDataAfterExecution;

import com.thekuzea.sandbox.quartz.csv.CsvReader;

@Slf4j
@DisallowConcurrentExecution
@PersistJobDataAfterExecution
public class BillingReconciliationJob implements Job {

    public static final String FILE_PATH_PARAM_NAME = "filePath";

    public static final String SOURCE_SYSTEM_PARAM_NAME = "sourceSystem";

    public static final String BATCH_SIZE_PARAM_NAME = "batchSize";

    @Override
    public void execute(final JobExecutionContext jobExecutionContext) throws JobExecutionException {
        final JobDataMap jobDataMap = jobExecutionContext.getJobDetail().getJobDataMap();

        final String filePath = jobDataMap.getString(FILE_PATH_PARAM_NAME);
        final String sourceSystem = jobDataMap.getString(SOURCE_SYSTEM_PARAM_NAME);
        final int batchSize = jobDataMap.getInt(BATCH_SIZE_PARAM_NAME);

        log.info("Initiating billing reconciliation job, from: {}, source: {}, with batch size: {}", filePath, sourceSystem, batchSize);

        try {
            long computedOrdersAmount = CsvReader.batchReadTransformLogDocument(filePath, batchSize);
            log.info("Computed orders: {}", computedOrdersAmount);
        } catch (IOException e) {
            log.error("Error reading orders from file {}, {}", filePath, e.getMessage());
            throw new JobExecutionException(e);
        }
    }
}
