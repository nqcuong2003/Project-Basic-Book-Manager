package Video07;

import Video07.GirlFriend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class HelloPrimaryQualifierApplication {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(HelloPrimaryQualifierApplication.class, args);

        GirlFriend girlFriend = context.getBean(GirlFriend.class);

        System.out.println("girlfriend: "+girlFriend);
        System.out.println("outfit of girl friend: "+girlFriend.outfit);
    }
}
