package org.example.booksprojectspring.handler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomAuthenticationFailureHandler extends SimpleUrlAuthenticationFailureHandler {

    @Override
    public void onAuthenticationFailure(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException exception
    ) throws IOException {

        String redirectUrl = "/login?error";

        if (exception instanceof InternalAuthenticationServiceException) {
            redirectUrl = "/login?error=locked";
        }

        else if (exception instanceof BadCredentialsException) {
            redirectUrl = "/login?error=incorrect";
        }

        getRedirectStrategy().sendRedirect(request, response, redirectUrl);
    }
}
