import java.util.logging.Logger;


import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



    @RestController
    public class CircuitBrakerController {

        private Logger logger = LoggerFactory.getLogger(CircuitBrakerController.class);

        @GetMapping("/sample-api")
        // @Retry(name = "sample-api" , fallbackMethod = "hardcodeResponse")
        //@CircuitBreaker(name = "sample-api" , fallbackMethod = "hardcodeResponse")
        //@RateLimiter(name = "defailt")   //in 10s only send 1000 requests
        @Bulkhead(name = "sample-api")
        public String sampleApi() {
            Logger.info("sample api call recived");
            ResponseEntinty<String> forEntity = RestTemplate().getForEntity("http:localhost:1234", String.class);
            return "sampleApi";
        }

        public String hardcodeResponse(Exception ex) {
            return "hardcodeResponse";
        }
    }

