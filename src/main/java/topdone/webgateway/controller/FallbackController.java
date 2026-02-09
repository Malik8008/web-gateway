package topdone.webgateway.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class FallbackController {
    private final MessageSource messageSource;

    @RequestMapping("/fallback")
    public ResponseEntity<Map<String, String>> fallback(Locale locale) {

        String message = messageSource.getMessage(
                "fallback.service.unavailable",
                null,
                locale
        );

        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of("message", message));
    }
}
