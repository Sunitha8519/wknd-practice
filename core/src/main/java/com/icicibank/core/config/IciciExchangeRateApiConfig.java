package com.icicibank.core.config;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(
        name = "ICICI Exchange Rate API Config",
        description = "Configuration for ICICI Exchange Rate API"
)
public @interface IciciExchangeRateApiConfig {

    @AttributeDefinition(name = "API URL")
    String apiUrl();



    @AttributeDefinition(name = "Rate API Key")
    String rateApiKey();
}