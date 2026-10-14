package com.thekuzea.sandbox.java21.parallel;

import java.util.concurrent.TimeUnit;

class ExternalServicePoller {

  boolean checkService(String serviceName) {
    try {
      TimeUnit.MILLISECONDS.sleep(150L);
    } catch (InterruptedException e) {
      return false;
    }
    return true;
  }
}
