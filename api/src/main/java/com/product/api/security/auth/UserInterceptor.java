package com.product.api.security.auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Set;

@Component
@Slf4j
public class UserInterceptor implements HandlerInterceptor
{


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception
    {
        log.info("NATALIE controller entered UserInterceptor AND preHandle");

        String userId = request.getHeader("X-User-Id");
        log.info("NATALIE userId is "+userId);

        String rolesSetSring = request.getHeader("X-User-RoleSet");
        log.info("NATALIE String rolesSetSring = in string are  = "+rolesSetSring);

        String rolesString = request.getHeader("X-User-Roles");
        log.info("NATALIE String rolesString = in string are  = "+rolesString);

        String authoritiesString = request.getHeader("X-User-Authorities");
        log.info("NATALIE String authoritiesString =  in string are  = "+authoritiesString);



        // If gateway did not send headers → reject
        if (userId == null || rolesSetSring == null || rolesString == null || authoritiesString == null)
        {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        Set<String> roleSet = Set.of(rolesSetSring.split(","));
        log.info("NATALIE Set<String> roleSet =  "+rolesSetSring);

        Set<String> roles = Set.of(rolesString.split(","));
        log.info("NATALIE Set<String> roles =  "+roles);

        Set<String> authorities = Set.of(authoritiesString.split(","));
        log.info("NATALIE Set<String> authorities  = "+authorities);

        UserContextHolder.set( new UserContext(Long.parseLong(userId), authorities ));

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        UserContextHolder.clear();
    }
}
