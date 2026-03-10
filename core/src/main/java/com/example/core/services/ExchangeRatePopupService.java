package com.example.core.services;

import com.example.core.models.ExchangeRatePopup;

public interface ExchangeRatePopupService {

    /**
     * Fetches the exchange rate data from the configured API.
     *
     * @param countryCode The country code for which the exchange rate is required.
     * @return ExchangeRatePopup object containing the exchange rate data.
     */
    ExchangeRatePopup getExchangeRate(String countryCode);
}