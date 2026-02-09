package topdone.webgateway.filter;

import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Order(value = 1)
@Slf4j
@Component
public class LoggingFilter implements WebFilter {
    @Override
    public @NonNull Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        log.info("Request Path: {}" , exchange.getRequest().getURI());
        return chain.filter(exchange)
                .doOnSuccess(aVoid -> log.info("Response Status: {}" , exchange.getResponse().getStatusCode()));
    }
}
