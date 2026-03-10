package com.example.core.config;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(
    name = "Exchange Rate Popup Configuration",
    description = "Configuration for Exchange Rate Popup API integration."
)
public @interface ExchangeRatePopupConfig {

    @AttributeDefinition(
        name = "API Endpoint",
        description = "The URL of the exchange rate API."
    )
    String apiEndpoint() default "https://api.example.com/exchange-rate";

    @AttributeDefinition(
        name = "API Key",
        description = "The API key for authentication."
    )
    String apiKey() default "";

    @AttributeDefinition(
        name = "Timeout",
        description = "Timeout for API requests in milliseconds."
    )
    int timeout() default 5000;
}