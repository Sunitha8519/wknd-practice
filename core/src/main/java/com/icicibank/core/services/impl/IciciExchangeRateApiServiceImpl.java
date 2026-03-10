package com.icicibank.core.services.impl;
import org.apache.http.client.methods.HttpGet;

import com.icicibank.core.config.IciciExchangeRateApiConfig;
import com.icicibank.core.services.IciciExchangeRateApiService;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.osgi.service.component.annotations.*;
import org.osgi.service.metatype.annotations.Designate;

import java.nio.charset.StandardCharsets;

@Component(
        service = IciciExchangeRateApiService.class,
        immediate = true
)
@Designate(ocd = IciciExchangeRateApiConfig.class)
public class IciciExchangeRateApiServiceImpl implements IciciExchangeRateApiService {

    private String apiUrl;
    private String rateApiKey;

    @Activate
    protected void activate(IciciExchangeRateApiConfig config) {
        this.apiUrl = config.apiUrl();
        this.rateApiKey = config.rateApiKey();
    }

   @Override
public String fetchExchangeRate(String countryCode) {

    try {

        String url = apiUrl + "?base=USD&symbols=" + countryCode;

        CloseableHttpClient client = HttpClients.createDefault();
        HttpGet get = new HttpGet(url);

        CloseableHttpResponse response = client.execute(get);

        String apiResponse = EntityUtils.toString(response.getEntity());

        return apiResponse;

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}
}