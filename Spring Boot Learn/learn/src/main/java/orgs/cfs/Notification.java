package orgs.cfs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Notification {
    @Autowired
    private MessagingService messaging;

    public MessagingService getMessaging() {
        return messaging;
    }

    public void setMessaging(MessagingService messaging) {
        this.messaging = messaging;
    }

    public void getNotify(){
        System.out.println(messaging.getMessages());
    }
}
