package interview.springboot.predeploy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DeploymentOrderController {

    private static final Path MARKER = Path.of("/tmp/pre-deploy-marker");

    @GetMapping("/api/deployment-order")
    public String deploymentOrder() throws IOException {
        return Files.readString(MARKER);
    }
}
