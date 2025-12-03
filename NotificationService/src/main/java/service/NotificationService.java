package service;

import dto.request.NotificationRequest;
import model.NotificationLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import repository.NotificationLogRepository;

import java.time.LocalDateTime;

@Service
public class NotificationService {
    @Autowired
    private JavaMailSender javaMailSender;
    @Autowired
    private NotificationLogRepository notificationLogRepository;

    public void sendNotification(NotificationRequest notificationRequest){

        var email = new SimpleMailMessage();
        email.setFrom(notificationRequest.getEmailFrom());
        email.setTo(notificationRequest.getEmailTo());
        email.setText(notificationRequest.getMessage());
        javaMailSender.send(email);

        var log = new NotificationLog();
        log.setDate(LocalDateTime.now());
        log.setMessage(notificationRequest.getMessage());
        log.setEmailFrom(notificationRequest.getEmailFrom());
        log.setEmailTo(notificationRequest.getEmailTo());

        notificationLogRepository.save(log);
    }
}
