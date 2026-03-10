package com.icicibank.core.constants;

public interface ExchangeRateApiConstants {

    // API Configuration Constants
    public static final String API_URL = "https://apibankingonesandbox.icicibank.com/api/v1/Exchange_Rate";
    public static final String API_KEY_LABEL = "API Key";
    public static final String SECRET_KEY_LABEL = "Secret Key";
    public static final String PUBLIC_KEY_PATH = "/apps/yourproject/certs/ICICIPubKey.cer";
    public static final String PRIVATE_KEY_PATH = "/apps/yourproject/certs/PrivateKey.p12";
    public static final String PRIVATE_KEY_PASSWORD = "yourPrivateKeyPassword";

    // Request and Response Constants
    public static final String COUNTRY_CODE = "countryCode";
    public static final String EXCHANGE_RATE = "exchangeRate";
    public static final String RESPONSE_STATUS = "status";
    public static final String RESPONSE_MESSAGE = "message";
}