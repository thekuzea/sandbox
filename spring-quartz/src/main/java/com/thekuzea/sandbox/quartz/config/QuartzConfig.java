package com.thekuzea.sandbox.quartz.config;

import javax.sql.DataSource;

import org.quartz.Scheduler;
import org.quartz.spi.JobFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import com.thekuzea.sandbox.quartz.engine.QuartzUtils;
import com.thekuzea.sandbox.quartz.job.BillingJobListener;

import static org.quartz.impl.matchers.GroupMatcher.jobGroupEquals;

import static com.thekuzea.sandbox.quartz.engine.QuartzGroup.BILLING_GROUP_NAME;

@Configuration
public class QuartzConfig {

    @Bean
    public Scheduler billingScheduler(final DataSource dataSource,
                                      final BillingJobListener billingJobListener,
                                      @Qualifier("autowiringSpringBeanJobFactory") final JobFactory autowiringSpringBeanJobFactory) throws Exception {

        final Resource quartzPropertiesResource = new ClassPathResource("billing-quartz.properties");
        final Scheduler billingScheduler = QuartzUtils.createScheduler(quartzPropertiesResource, dataSource, autowiringSpringBeanJobFactory);

        billingScheduler.start();
        billingScheduler.getListenerManager().addJobListener(billingJobListener, jobGroupEquals(BILLING_GROUP_NAME));

        return billingScheduler;
    }
}
