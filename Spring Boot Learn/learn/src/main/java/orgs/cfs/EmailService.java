package orgs.cfs;

import org.springframework.stereotype.Service;

@Service
public class EmailService implements MessagingService{
    @Override
    public String getMessages() {
        return "Email: You have a new message";
    }
}
