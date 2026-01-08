
package com.example.orders.api;

import com.example.orders.dto.CreateOrderRequest;
import com.example.orders.dto.OrderCreatedEvent;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public OrderController(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreateOrderRequest req,
                                    @RequestHeader(name = "X-Trace-Id", required = false) String traceId) {
        String key = req.orderId();
        String correlation = (traceId != null && !traceId.isBlank()) ? traceId : UUID.randomUUID().toString();

        OrderCreatedEvent event = new OrderCreatedEvent(
                req.orderId(), req.userId(), req.amount(), req.currency(),
                Instant.now().toEpochMilli(), correlation
        );

        kafkaTemplate.send("orders.created", key, event);
        return ResponseEntity.accepted().body("Order accepted: " + req.orderId());
    }
}
