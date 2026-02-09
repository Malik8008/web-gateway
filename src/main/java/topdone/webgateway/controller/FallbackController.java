package topdone.webgateway.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class FallbackController {
    @RequestMapping("/fallback")
    public Map<String, String> fallback() {
        return Map.of(
                "message", "Service temporarily unavailable. Please try again later."
        );
    }
}
