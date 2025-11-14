package nl.sdbgroep.security.web;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PrivateController {


    @GetMapping("/api/private")
    public String privateEndpoint() {
        return "This is a private endpoint.";
    }
}
