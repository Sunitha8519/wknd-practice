package com.example.core.models;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.Optional;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;

import com.example.core.services.ExchangeRatePopupService;

@Model(
    adaptables = Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class ExchangeRatePopup {

    @ValueMapValue
    private String popupContent;

    @ValueMapValue
    private String variationType; // "static" or "api"

    @ValueMapValue(name = "fallback-rate")
    private String fallbackRate;

    @ValueMapValue
    private String ctaText;

    @ValueMapValue
    private String ctaLink;

    @ValueMapValue
    private String ctaTarget;

    @ValueMapValue(name = "countryCode")
    @Optional
    private String countryCode;

    @OSGiService
    private ExchangeRatePopupService exchangeRatePopupService;

    private String exchangeRate;

    @PostConstruct
    protected void init() {
        if ("api".equalsIgnoreCase(variationType) && exchangeRatePopupService != null) {
            // Use the OSGi service to fetch the API rate
            com.example.core.models.ExchangeRatePopup apiResult = exchangeRatePopupService.getExchangeRate(countryCode != null ? countryCode : "UK");
            if (apiResult != null && apiResult.getExchangeRate() != null) {
                this.exchangeRate = apiResult.getExchangeRate();
            } else {
                this.exchangeRate = fallbackRate;
            }
        } else {
            this.exchangeRate = fallbackRate;
        }
    }

    public String getPopupContent() {
        return popupContent;
    }

    public String getVariationType() {
        return variationType;
    }

    public String getFallbackRate() {
        return fallbackRate;
    }

    public String getCtaText() {
        return ctaText;
    }

    public String getCtaLink() {
        return ctaLink;
    }

    public String getCtaTarget() {
        return ctaTarget;
    }

    public String getExchangeRate() {
        return exchangeRate;
    }
}