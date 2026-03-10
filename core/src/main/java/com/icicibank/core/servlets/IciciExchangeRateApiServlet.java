package com.icicibank.core.servlets;

import com.icicibank.core.services.IciciExchangeRateApiService;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.servlet.Servlet;
import java.io.IOException;

@Component(
        service = Servlet.class,
        property = {
                "sling.servlet.paths=/bin/icici/exchange-rate-api",
                "sling.servlet.methods=GET"
        }
)
public class IciciExchangeRateApiServlet extends SlingAllMethodsServlet {

    @Reference
    private IciciExchangeRateApiService iciciExchangeRateApiService;

    @Override
    protected void doGet(SlingHttpServletRequest request,
                         SlingHttpServletResponse response)
            throws IOException {

        String country = request.getParameter("country");

        String result =
                iciciExchangeRateApiService.fetchExchangeRate(country);

        response.setContentType("application/json");
        response.getWriter().write(result);
    }
}