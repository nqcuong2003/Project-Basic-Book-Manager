package Video07;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("bikini")
public class Bikini implements Outfit{

    @Override
    public void wear() {
        System.out.println("dang mac bikini");
    }
}
