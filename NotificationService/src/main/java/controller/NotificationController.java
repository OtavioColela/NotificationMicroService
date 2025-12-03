package controller;

import dto.request.NotificationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.NotificationService;

@RestController
@RequestMapping("/notificacao")
public class NotificationController {
    @Autowired
    private NotificationService notificationService;

    public ResponseEntity<?> sendNotification(@RequestBody NotificationRequest notificationRequest){
        notificationService.sendNotification(notificationRequest);
        return ResponseEntity.noContent().build();
    }

}
