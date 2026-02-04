package com.thekuzea.sandbox.statemachine.order.mapper;

import java.time.ZoneOffset;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import com.thekuzea.sandbox.statemachine.order.persistence.model.Order;
import com.thekuzea.sandbox.statemachine.order.dto.OrderDto;
import com.thekuzea.sandbox.statemachine.support.DateUtils;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class OrderMapper {

    public static OrderDto mapToDto(final Order order) {
        return OrderDto.builder()
                .orderId(order.getOrderId())
                .customerId(order.getCustomerId())
                .description(order.getDescription())
                .orderState(order.getOrderState())
                .orderDateTime(DateUtils.toLocalDateTime(order.getOrderDateTime(), order.getTimezone()))
                .timezone(order.getTimezone())
                .lastUpdatedUtcDateTime(DateUtils.toUtcLocalDateTime(order.getLastUpdatedUtcDateTime()))
                .build();
    }

    public static Order mapToEntity(final OrderDto order) {
        final ZoneOffset zoneOffset = DateUtils.toZoneOffset(order.getOrderDateTime(), order.getTimezone());
        return Order.builder()
                .orderId(order.getOrderId())
                .customerId(order.getCustomerId())
                .description(order.getDescription())
                .orderState(order.getOrderState())
                .orderDateTime(DateUtils.toTimestampAtZone(order.getOrderDateTime(), zoneOffset))
                .timezone(order.getTimezone())
                .utcOrderDateTime(DateUtils.toTimestampAtZone(order.getOrderDateTime(), ZoneOffset.UTC))
                .build();
    }
}
