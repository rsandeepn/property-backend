package com.propertymithra.propertymithra_api.security;

import com.propertymithra.propertymithra_api.common.exception.UnauthorizedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public final class SecurityUtils {

    private SecurityUtils() {
    }

    public static AuthUserPrincipal getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !(authentication.getPrincipal() instanceof AuthUserPrincipal principal)) {
            throw new UnauthorizedException("User is not authenticated");
        }

        return principal;
    }

    public static Long getCurrentUserId() {
        return getCurrentUser().getUserId();
    }
}
