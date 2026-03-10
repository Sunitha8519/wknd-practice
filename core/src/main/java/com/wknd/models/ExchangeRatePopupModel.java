package com.wknd.models;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
        adaptables = SlingHttpServletRequest.class,
        adapters = ExchangeRatePopupModel.class,
        resourceType = "wknd/components/exchange-rate-popup",
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)

public class ExchangeRatePopupModel {

    @ValueMapValue
    private String exchangerate;

    @ValueMapValue
    private String popupcontent;

    @ValueMapValue
    private String ctaText;

    @ValueMapValue
    private String defaultLinkUrl;

    @ValueMapValue
    private String target;

    @ValueMapValue
    private String variant;

    public String getExchangeRateText() {
        return exchangerate;
    }

    public String getPopupContent() {
        return popupcontent;
    }

    public String getCtaText() {
        return ctaText;
    }

    public String getDefaultLinkUrl() {
        return defaultLinkUrl;
    }

    public String getTarget() {
        return target;
    }

    public String getVariant() {
        return variant;
    }

    public boolean isGenericVariant() {
        return "v1".equalsIgnoreCase(variant);
    }
}