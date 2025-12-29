package com.sriram.orderservice.kafka;

import com.sriram.domainservice.domain.OrderEvent;
import org.apache.kafka.clients.admin.NewTopic;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private  static  final Logger LOGGER= LoggerFactory.getLogger(OrderProducer.class);
    @Autowired
    private NewTopic newTopic;
    @Autowired
    private KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public  void sendMessage(OrderEvent event){
        LOGGER.info(String.format("order event => %s",event.toString()));
        //create message
        Message<OrderEvent> message= MessageBuilder
                .withPayload(event)
                .setHeader(KafkaHeaders.TOPIC,newTopic.name())
                .build();
        kafkaTemplate.send(message).whenComplete((result, ex) -> {
            if (ex == null) {
                LOGGER.info(
                        "✅ Message sent successfully | topic={}, partition={}, offset={}",
                        result.getRecordMetadata().topic(),
                        result.getRecordMetadata().partition(),
                        result.getRecordMetadata().offset()
                );
            } else {
                LOGGER.error("❌ Failed to send message", ex);
            }
        });

    }
}
