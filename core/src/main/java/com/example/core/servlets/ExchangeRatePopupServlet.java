package com.example.core.servlets;

import com.example.core.models.ExchangeRatePopup;
import com.example.core.services.ExchangeRatePopupService;
import com.google.gson.Gson;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.api.servlets.HttpConstants;
import org.apache.sling.servlets.annotations.SlingServletPaths;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.Servlet;
import java.io.IOException;

@Component(service = Servlet.class,
        property = {
                "sling.servlet.methods=" + HttpConstants.METHOD_GET,
                "sling.servlet.paths=/bin/exchange-rate-popup"
        })
@SlingServletPaths("/bin/exchange-rate-popup")
public class ExchangeRatePopupServlet extends SlingAllMethodsServlet {

    private static final Logger LOG = LoggerFactory.getLogger(ExchangeRatePopupServlet.class);

    @Reference
    private ExchangeRatePopupService exchangeRatePopupService;

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response) throws IOException {
        String countryCode = request.getParameter("countryCode");
        if (countryCode == null || countryCode.isEmpty()) {
            response.setStatus(SlingHttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("Missing required parameter: countryCode");
            return;
        }

        ExchangeRatePopup exchangeRate = exchangeRatePopupService.getExchangeRate(countryCode);
        if (exchangeRate != null) {
            response.setContentType("application/json");
            response.getWriter().write(new Gson().toJson(exchangeRate));
        } else {
            response.setStatus(SlingHttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("Failed to fetch exchange rate data");
        }
    }
}