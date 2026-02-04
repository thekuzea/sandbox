package com.thekuzea.sandbox.quartz.csv;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CsvReader {

    private static final String COLUMN_DELIMITER = ",";

    private static final int ORDER_ID_COLUMN = 0;

    private static final int CUSTOMER_NAME_COLUMN = 1;

    private static final int PRODUCT_COLUMN = 2;

    private static final int QUANTITY_COLUMN = 3;

    private static final int PRICE_COLUMN = 4;

    private static final int ORDER_DATE_COLUMN = 5;

    private static final int STATUS_COLUMN = 6;

    public static long batchReadTransformLogDocument(final String filePath, final int batchSize) throws IOException {
        long orderCount = 0L;
        final List<OrderDto> orderDtoTransformedDocument = new ArrayList<>();

        final File file = new File(filePath);
        final Path path = Path.of(file.getAbsolutePath());
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            boolean isHeader = true;

            while ((line = reader.readLine()) != null) {
                // first line is always header, ignore it
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                final OrderDto orderDto = transformLineToDto(line);
                orderDtoTransformedDocument.add(orderDto);
                orderCount++;

                if (orderDtoTransformedDocument.size() >= batchSize) {
                    logOrderIds(orderDtoTransformedDocument);
                    orderDtoTransformedDocument.clear();
                }
            }
        }

        return orderCount;
    }

    private static OrderDto transformLineToDto(final String line) {
        final String[] columns = line.split(COLUMN_DELIMITER);

        final int orderId = Integer.parseInt(columns[ORDER_ID_COLUMN]);
        final String customerName = columns[CUSTOMER_NAME_COLUMN];
        final String product = columns[PRODUCT_COLUMN];
        final int quantity = Integer.parseInt(columns[QUANTITY_COLUMN]);
        final double price = Double.parseDouble(columns[PRICE_COLUMN]);
        final String orderDate = columns[ORDER_DATE_COLUMN];
        final String status = columns[STATUS_COLUMN];

        return OrderDto.builder()
                .orderId(orderId)
                .customerName(customerName)
                .product(product)
                .quantity(quantity)
                .price(price)
                .orderDate(orderDate)
                .status(status)
                .build();
    }

    private static void logOrderIds(final List<OrderDto> orders) {
        final List<Integer> orderIds = orders.stream()
                .map(OrderDto::getOrderId)
                .toList();

        log.info("Read batch with size: {} of: {} order IDs", orderIds.size(), orderIds);
    }
}
