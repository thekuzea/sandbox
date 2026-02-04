package com.thekuzea.sandbox.quartz.service;

public interface BillingService {

    void reconcile(String filePath, String sourceSystem, int batchSize);
}
