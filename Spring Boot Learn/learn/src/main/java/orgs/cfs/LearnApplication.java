package orgs.cfs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LearnApplication implements CommandLineRunner {

    @Autowired
    Notification notification;

    public static void main(String[] args) {
		SpringApplication.run(LearnApplication.class, args);
	}
    public void run(String... args){
          notification.getNotify();
    }

}
