package com.thekuzea.sandbox.statemachine.order.persistence.model;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "T_ORDER")
public class Order {

    @Id
    @Column(name = "ORDER_ID", columnDefinition = "VARCHAR(36)", unique = true)
    private String orderId;

    @Column(name = "CUSTOMER_ID", columnDefinition = "VARCHAR(36)", nullable = false)
    private String customerId;

    @Column(name = "DESCRIPTION", columnDefinition = "VARCHAR(255)", nullable = false)
    private String description;

    @Column(name = "ORDER_STATE", columnDefinition = "VARCHAR(30)", nullable = false)
    private OrderState orderState;

    @Column(name = "ORDER_DATE_TIME", columnDefinition = "TIMESTAMP", nullable = false)
    private Timestamp orderDateTime;

    @Column(name = "TIMEZONE", columnDefinition = "VARCHAR(30)", nullable = false)
    private String timezone;

    @Column(name = "UTC_ORDER_DATE_TIME", columnDefinition = "TIMESTAMP", nullable = false)
    private Timestamp utcOrderDateTime;

    @Column(name = "LAST_UPDATED_UTC_DATE_TIME", columnDefinition = "TIMESTAMP", nullable = false)
    private Timestamp lastUpdatedUtcDateTime;
}
