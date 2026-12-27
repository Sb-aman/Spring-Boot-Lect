package aman.example.interceptorDemo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthenticationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        String apiKet = request.getHeader("x-api-key");

        if (apiKet != null && !apiKet.equals("1234")) {

            response.getWriter().write("{\n" +
                    "    \"message\":\"your are not authorized to perform this action\"\n" +
                    "}");
            return false;
        }
        return true;
    }


}
