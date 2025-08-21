package com.zengcode.springvt.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "spring.threads.virtual.enabled=true"
)
class VirtualThreadWebIT {

    @LocalServerPort
    int port;

    @Autowired
    TestRestTemplate rest;

    @Test
    void request_should_run_on_virtual_thread() {
        var resp = rest.getForEntity("http://localhost:" + port + "/orders/123", String.class);
        assertEquals(HttpStatus.OK, resp.getStatusCode());
        assertEquals("true", resp.getHeaders().getFirst("X-Thread-Virtual"));
    }
}