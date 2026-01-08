
package com.example.orders.notification;

import com.example.orders.dto.OrderCreatedEvent;
import com.example.orders.store.ProcessedEvent;
import com.example.orders.store.ProcessedEventRepository;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    private final ProcessedEventRepository repo;

    public NotificationListener(ProcessedEventRepository repo) {
        this.repo = repo;
    }

    @KafkaListener(topics = "orders.created", groupId = "notification-service")
    public void onOrderCreated(ConsumerRecord<String, OrderCreatedEvent> record, Acknowledgment ack) {
        String dedupeKey = "notify:" + record.topic() + ":" + record.partition() + ":" + record.offset();
        if (repo.existsById(dedupeKey)) {
            ack.acknowledge();
            return;
        }

        OrderCreatedEvent evt = record.value();
        // Simulate sending a notification (email/SMS/push)

        repo.save(new ProcessedEvent(dedupeKey));
        ack.acknowledge();
    }
}
