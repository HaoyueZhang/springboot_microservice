package com.jayne.explore.sping.notificationservice.service;

import com.jayne.explore.sping.orderservice.event.OrderPlacedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final JavaMailSender javaMailSender;

    @KafkaListener(topics = "order-placed")
    public void listen(OrderPlacedEvent orderPlacedEvent) {
        log.info("Get Message from order-place topic {}", orderPlacedEvent);

        MimeMessagePreparator messagePreparator = mimeMessage -> {
            MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage);
            messageHelper.setFrom("microservice.notificationservice@example.com");
            messageHelper.setTo(orderPlacedEvent.getEmail());
            messageHelper.setSubject("Your Order OrderNumber "
                                    + orderPlacedEvent.getOrderNumber()
                                    + " is placed successfully");
            messageHelper.setText(String.format("""
                    Hi,
                    
                    Your order with order number %s is now placed successfully.
                    
                    Best Regards
                    Notification Service
                    """
                    , orderPlacedEvent.getOrderNumber()));
        };

        try {
            javaMailSender.send(messagePreparator);
            log.info("Order Notification email sent!!!");
        }
        catch (MailException me) {
            log.error("Exception occurred when sending mail", me);
            throw new RuntimeException("Exception occured when sending mail to "
                    + orderPlacedEvent.getEmail(), me);
        }

    }
}
