package com.vinya.haircare.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CurrentCustomerService {
    /**
     * Integration point: assumes Authentication.getName() returns the signed-in customer's email.
     * If your group uses a customer ID or a custom UserDetails object, adapt this method to that model.
     */
    public String currentEmail() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()
                || "anonymousUser".equals(authentication.getPrincipal())) {
            throw new IllegalStateException("Please sign in to use hair care features.");
        }
        return authentication.getName().trim().toLowerCase();
    }
}
