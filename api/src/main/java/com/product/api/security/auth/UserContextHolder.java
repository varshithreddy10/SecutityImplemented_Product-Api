package com.product.api.security.auth;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class UserContextHolder
{

    private static final ThreadLocal<UserContext> CONTEXT = new ThreadLocal<>();

    private UserContextHolder()
    {

    }

    public static void set(UserContext context)
    {
        log.info("NATALIE control entered the UserContextHolder and the context is "+context);
        CONTEXT.set(context);
        log.info("NATALIE after setting the context in the UserContextHolder context userId is = "+UserContextHolder.get().getUserId());
        log.info("NATALIE after setting the context in the UserContextHolder context authorities  are = "+UserContextHolder.get().getAuthorities());
    }

    public static UserContext get() {
        return CONTEXT.get();
    }

    public static void clear() {
        CONTEXT.remove();
    }
}
