package com.corhuila.gateway;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.web.servlet.function.RequestPredicates.path;

@SpringBootApplication
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }

    @Bean
    RouterFunction<ServerResponse> gatewayRoutes(
            @Value("${services.customer.url}") String customerUrl,
            @Value("${services.product.url}") String productUrl,
            @Value("${services.cart.url}") String cartUrl,
            @Value("${services.purchase.url}") String purchaseUrl,
            @Value("${services.invoice.url}") String invoiceUrl
    ) {
        return route("customer-route")
                .route(path("/api/v1/customers/**"), http())
                .before(uri(customerUrl))
                .build()
                .and(route("product-route")
                        .route(path("/api/v1/products/**"), http())
                        .before(uri(productUrl))
                        .build())
                .and(route("category-route")
                        .route(path("/api/v1/categories/**"), http())
                        .before(uri(productUrl))
                        .build())
                .and(route("cart-route")
                        .route(path("/api/v1/carts/**"), http())
                        .before(uri(cartUrl))
                        .build())
                .and(route("purchase-route")
                        .route(path("/api/v1/purchases/**"), http())
                        .before(uri(purchaseUrl))
                        .build())
                .and(route("invoice-route")
                        .route(path("/api/v1/invoices/**"), http())
                        .before(uri(invoiceUrl))
                        .build());
    }
}
