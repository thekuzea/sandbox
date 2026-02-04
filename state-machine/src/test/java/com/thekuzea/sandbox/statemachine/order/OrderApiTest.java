package com.thekuzea.sandbox.statemachine.order;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.thekuzea.sandbox.statemachine.order.dto.OrderDto;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class OrderApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void orderHappyFlow() throws Exception {
        final String orderDtoAsString = createOrderDtoAsString();

        // create
        final MvcResult result = mockMvc.perform(
                        post("/order/create")
                                .contentType(APPLICATION_JSON)
                                .content(orderDtoAsString)
                )
                .andDo(print())
                .andExpect(status().isCreated())
                .andReturn();

        final String orderId = result.getResponse().getHeader("x-order-id");

        // validate
        mockMvc.perform(post("/order/validate/{orderId}", orderId))
                .andDo(print())
                .andExpect(status().isAccepted());

        // request payment
        mockMvc.perform(post("/order/request-payment/{orderId}", orderId))
                .andDo(print())
                .andExpect(status().isAccepted());

        mockMvc.perform(get("/order/{orderId}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderStatus").value("PAYMENT_PENDING"));

        // receive payment
        mockMvc.perform(post("/order/receive-payment/{orderId}", orderId))
                .andDo(print())
                .andExpect(status().isAccepted());

        mockMvc.perform(get("/order/{orderId}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderStatus").value("PAID"));

        // ship
        mockMvc.perform(post("/order/ship/{orderId}", orderId))
                .andDo(print())
                .andExpect(status().isAccepted());

        mockMvc.perform(get("/order/{orderId}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderStatus").value("SHIPPED"));

        // deliver
        mockMvc.perform(post("/order/deliver/{orderId}", orderId))
                .andDo(print())
                .andExpect(status().isAccepted());

        mockMvc.perform(get("/order/{orderId}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderStatus").value("DELIVERED"));
    }

    private String createOrderDtoAsString() throws JsonProcessingException {
        final OrderDto orderDto = OrderDto.builder()
                .customerId("customer1")
                .description("cookies")
                .orderDateTime(LocalDateTime.now())
                .timezone(ZoneOffset.systemDefault().getId())
                .build();

        final ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        return objectMapper.writeValueAsString(orderDto);
    }
}
