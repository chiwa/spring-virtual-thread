package com.zengcode.springvt.service;

import com.zengcode.springvt.dto.OrderDto;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    public OrderDto findById(String id) {
        // สมมติเป็น I/O ที่บล็อก (เช่น เรียก DB/HTTP)
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        return new OrderDto(id, "Demo Order");
    }
}
