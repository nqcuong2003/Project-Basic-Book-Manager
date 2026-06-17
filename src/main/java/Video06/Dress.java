package Video06;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class Dress {
    public String wear;

    public void wear() {
        System.out.println("dang mac vay");
    }
}
