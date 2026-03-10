package com.example.core.services.impl;

import com.example.core.config.ExchangeRatePopupConfig;
import com.example.core.models.ExchangeRatePopup;
import com.example.core.services.ExchangeRatePopupService;
import com.google.gson.Gson;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.metatype.annotations.Designate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@Component(service = ExchangeRatePopupService.class, immediate = true)
@Designate(ocd = ExchangeRatePopupConfig.class)
public class ExchangeRatePopupServiceImpl implements ExchangeRatePopupService {

    private static final Logger LOG = LoggerFactory.getLogger(ExchangeRatePopupServiceImpl.class);

    private String apiEndpoint;
    private String apiKey;
    private int timeout;

    @Activate
    @Modified
    protected void activate(ExchangeRatePopupConfig config) {
        this.apiEndpoint = config.apiEndpoint();
        this.apiKey = config.apiKey();
        this.timeout = config.timeout();
    }

    @Override
    public ExchangeRatePopup getExchangeRate(String countryCode) {
        String url = String.format("%s?CountryCode=%s", apiEndpoint, countryCode);
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(url);
            request.addHeader("Authorization", "Bearer " + apiKey);

            try (CloseableHttpResponse response = httpClient.execute(request)) {
                String jsonResponse = EntityUtils.toString(response.getEntity());
                Gson gson = new Gson();
                return gson.fromJson(jsonResponse, ExchangeRatePopup.class);
            }
        } catch (IOException e) {
            LOG.error("Error fetching exchange rate data", e);
        }
        return null;
    }
}