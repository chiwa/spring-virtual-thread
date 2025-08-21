package com.zengcode.springvt.controller;

import com.zengcode.springvt.dto.OrderDto;
import com.zengcode.springvt.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
class OrderController {
    private final OrderService orderService;

    OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    ResponseEntity<OrderDto> get(@PathVariable String id) {
        System.out.println("Thread: " + Thread.currentThread() + " virtual=" + Thread.currentThread().isVirtual());
        var dto = orderService.findById(id); // blocking DB/REST call ได้ปกติ
        return ResponseEntity.ok()
                .header("X-Thread-Virtual", String.valueOf(Thread.currentThread().isVirtual()))
                .body(dto);
    }
}