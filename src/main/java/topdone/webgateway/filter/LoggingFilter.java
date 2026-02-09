package topdone.webgateway.filter;

import lombok.NonNull;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Order(value = 1)
@Component
public class LoggingFilter implements WebFilter {
    @Override
    public @NonNull Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        System.out.println("Request Path: " + exchange.getRequest().getURI());
        return chain.filter(exchange)
                .doOnSuccess(aVoid -> System.out.println("Response Status: " + exchange.getResponse().getStatusCode()));
    }
}
