
package com.example.orders.payment;

import com.example.orders.dto.OrderCreatedEvent;
import com.example.orders.store.ProcessedEvent;
import com.example.orders.store.ProcessedEventRepository;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class PaymentListener {

    private final ProcessedEventRepository repo;

    public PaymentListener(ProcessedEventRepository repo) {
        this.repo = repo;
    }

    @KafkaListener(topics = "orders.created", groupId = "payment-service")
    @Transactional
    public void onOrderCreated(ConsumerRecord<String, OrderCreatedEvent> record, Acknowledgment ack) {
        String dedupeKey = "payment:" + record.topic() + ":" + record.partition() + ":" + record.offset();

        if (repo.findById(dedupeKey).isPresent()) {
            ack.acknowledge();
            return;
        }

        OrderCreatedEvent evt = record.value();
        // Simulate payment processing (e.g., call PSP)

        repo.save(new ProcessedEvent(dedupeKey));
        ack.acknowledge();
    }
}
