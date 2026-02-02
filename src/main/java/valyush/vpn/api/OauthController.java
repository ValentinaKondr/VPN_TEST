package valyush.vpn.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OauthController {

    @GetMapping("/joke")
    public String joke() {
        return "Knock knock, Nick Knock";
    }

    @GetMapping("/news")
    public String news() {
        return "Nick Knock's a joke now. More at 6";
    }

    @GetMapping("/weather")
    public String weather() {
        return "Nick Knock is under snow";
    }
}
