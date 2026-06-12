package com.ijse.aad_75.controller;

import com.ijse.aad_75.constant.CommonResponse;
import com.ijse.aad_75.dto.OrderDTO;
import com.ijse.aad_75.dto.response.GetOrderDTO;
import com.ijse.aad_75.service.OrderService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

import static com.ijse.aad_75.constant.ResponseCode.OPERATION_SUCCESS;
import static com.ijse.aad_75.constant.ResponseMessage.SUCCESS_MESSAGE;

@RestController
@RequestMapping(value = "v1/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveOrder(@RequestBody OrderDTO orderDTO){
        orderService.saveOrder(orderDTO);
        return new CommonResponse(OPERATION_SUCCESS,SUCCESS_MESSAGE);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse filterOrders(
            @RequestParam(value = "orderDate",required = false)LocalDateTime orderDate
            ){
        List<OrderDTO> orderDTOS = orderService.filterOrders(orderDate);
        return new CommonResponse(OPERATION_SUCCESS,orderDTOS,SUCCESS_MESSAGE);
    }

    @GetMapping(value = "/{orderId}",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getOrderDetails(@PathVariable long orderId){
        GetOrderDTO orderDetails = orderService.getOrderDetails(orderId);
        return new CommonResponse(OPERATION_SUCCESS,orderDetails,SUCCESS_MESSAGE);
    }
}
