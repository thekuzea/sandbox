package com.thekuzea.sandbox.statemachine.order.api;

import java.util.List;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.thekuzea.sandbox.statemachine.order.dto.OrderCancellationDto;
import com.thekuzea.sandbox.statemachine.order.dto.OrderDto;

import static org.springframework.http.HttpStatus.ACCEPTED;
import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.OK;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RequestMapping("/order")
public interface OrderController {

    @ResponseStatus(OK)
    @GetMapping(path = "/all", produces = APPLICATION_JSON_VALUE)
    List<OrderDto> getAll(@RequestParam(name = "offset", defaultValue = "0") int offset,
                          @RequestParam(name = "limit", defaultValue = "50") int limit);

    @ResponseStatus(OK)
    @GetMapping(path = "/{orderId}", produces = APPLICATION_JSON_VALUE)
    OrderDto getOrderById(@PathVariable("orderId") String orderId);

    @ResponseStatus(CREATED)
    @PostMapping(path = "/create", consumes = APPLICATION_JSON_VALUE)
    void createOrder(@RequestBody OrderDto orderDto, HttpServletResponse response);

    @ResponseStatus(ACCEPTED)
    @PostMapping(path = "/cancel", consumes = APPLICATION_JSON_VALUE)
    void cancelOrder(@RequestBody OrderCancellationDto orderCancellationDto);

    @ResponseStatus(ACCEPTED)
    @PostMapping(path = "/validate/{orderId}")
    void validateOrder(@PathVariable("orderId") String orderId);

    @ResponseStatus(ACCEPTED)
    @PostMapping(path = "/request-payment/{orderId}")
    void requestPaymentForOrder(@PathVariable("orderId") String orderId);

    @ResponseStatus(ACCEPTED)
    @PostMapping(path = "/receive-payment/{orderId}")
    void receivePaymentForOrder(@PathVariable("orderId") String orderId);

    @ResponseStatus(ACCEPTED)
    @PostMapping(path = "/ship/{orderId}")
    void shipOrder(@PathVariable("orderId") String orderId);

    @ResponseStatus(ACCEPTED)
    @PostMapping(path = "/deliver/{orderId}")
    void deliverOrder(@PathVariable("orderId") String orderId);
}
