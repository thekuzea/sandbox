package com.thekuzea.sandbox.quartz.service;

import java.io.IOException;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.thekuzea.sandbox.quartz.csv.CsvReader;
import com.thekuzea.sandbox.quartz.engine.RandomExceptionIgnitor;

@Slf4j
@Service
public class BillingServiceImpl implements BillingService {

    @Override
    public void reconcile(final String filePath, final String sourceSystem, final int batchSize) {
        log.info("Initiating billing reconciliation job, from: {}, source: {}, with batch size: {}", filePath, sourceSystem, batchSize);

        try {
            RandomExceptionIgnitor.maybeThrowRandomException();
            long computedOrdersAmount = CsvReader.batchReadTransformLogDocument(filePath, batchSize);
            log.info("Computed orders: {}", computedOrdersAmount);
        } catch (IOException e) {
            log.error("Error reading orders from file {}, {}", filePath, e.getMessage());
        }
    }
}
