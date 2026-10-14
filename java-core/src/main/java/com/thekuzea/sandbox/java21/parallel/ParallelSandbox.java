package com.thekuzea.sandbox.java21.parallel;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class ParallelSandbox {

  public static void main(String[] args) {
    final ExternalServicePoller poller = new ExternalServicePoller();

    logTimeClassicThreadExecutor(poller);
    logTimeVirtualThreadExecutor(poller);
  }

  private static void logTimeClassicThreadExecutor(final ExternalServicePoller poller) {
    final long start = System.currentTimeMillis();

    try (final ExecutorService executorService = Executors.newFixedThreadPool(100)) {
      final AtomicInteger counter = new AtomicInteger(1);
      for (int i = 0; i < 1_000; i++) {
        executorService.submit(() -> poller.checkService("serviceName" + counter.getAndIncrement()));
      }
    }

    final long end = System.currentTimeMillis();
    System.out.println("Classic thread executor time elapsed: " + (end - start) + " ms");
  }

  private static void logTimeVirtualThreadExecutor(final ExternalServicePoller poller) {
    final long start = System.currentTimeMillis();

    try (final ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor()) {
      final AtomicInteger counter = new AtomicInteger(1);
      for (int i = 0; i < 1_000; i++) {
        executorService.submit(() -> poller.checkService("serviceName" + counter.getAndIncrement()));
      }
    }

    final long end = System.currentTimeMillis();
    System.out.println("Virtual thread executor time elapsed: " + (end - start) + " ms");
  }
}
