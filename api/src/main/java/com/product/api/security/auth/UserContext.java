package com.product.api.security.auth;

import java.util.Set;

public class UserContext
{
    private final Long userId;
    private final Set<String> authorities;

    public UserContext(Long userId, Set<String> authorities)
    {
        this.userId = userId;
        this.authorities = authorities;
    }

    public Long getUserId() {
        return userId;
    }

    public Set<String> getAuthorities() {
        return authorities;
    }
}
