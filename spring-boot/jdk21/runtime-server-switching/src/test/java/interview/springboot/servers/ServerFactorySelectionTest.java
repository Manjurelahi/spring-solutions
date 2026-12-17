package interview.springboot.servers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.servlet.server.ServletWebServerFactory;

@SpringBootTest
class ServerFactorySelectionTest {

    @Autowired
    private ServletWebServerFactory serverFactory;

    @Value("${expected.server.factory}")
    private String expectedFactory;

    @Test
    void startsWithTheServerSelectedByTheMavenProfile() {
        assertEquals(expectedFactory, serverFactory.getClass().getSimpleName());
    }
}
