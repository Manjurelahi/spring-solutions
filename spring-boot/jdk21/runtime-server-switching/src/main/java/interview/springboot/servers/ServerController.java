package interview.springboot.servers;

import org.springframework.boot.web.servlet.server.ServletWebServerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServerController {

    private final ServletWebServerFactory serverFactory;

    public ServerController(ServletWebServerFactory serverFactory) {
        this.serverFactory = serverFactory;
    }

    @GetMapping("/api/server")
    public String server() {
        return serverFactory.getClass().getSimpleName();
    }
}
