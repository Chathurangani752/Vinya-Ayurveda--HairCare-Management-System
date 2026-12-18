package com.vinyaayurveda.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Service
public class CurrentCustomerService {

    public String currentEmail() {
        ServletRequestAttributes attrs =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        if (attrs != null) {
            var request = attrs.getRequest();
            String headerEmail = request.getHeader("X-Customer-Email");
            if (headerEmail != null && !headerEmail.isBlank()) {
                return headerEmail.trim().toLowerCase();
            }
            String paramEmail = request.getParameter("email");
            if (paramEmail != null && !paramEmail.isBlank()) {
                return paramEmail.trim().toLowerCase();
            }
        }
        throw new IllegalStateException("Please sign in to use hair care features.");
    }
}
