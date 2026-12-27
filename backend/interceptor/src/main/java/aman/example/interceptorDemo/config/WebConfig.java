package aman.example.interceptorDemo.config;

import aman.example.interceptorDemo.interceptor.AuthenticationInterceptor;
import aman.example.interceptorDemo.interceptor.AuthorizationInterceptor;
import aman.example.interceptorDemo.interceptor.LoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    private LoggingInterceptor loggingInterceptor;
    private AuthenticationInterceptor authenticationInterceptor;
    private AuthorizationInterceptor authorizationInterceptor;
    WebConfig(LoggingInterceptor loggingInterceptor,
              AuthenticationInterceptor authenticationInterceptor
    , AuthorizationInterceptor authorizationInterceptor) {
        this.loggingInterceptor = loggingInterceptor;
        this.authenticationInterceptor = authenticationInterceptor;
        this.authorizationInterceptor = authorizationInterceptor;
    }

    @Override
   public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loggingInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/login");

        registry.addInterceptor(authenticationInterceptor) // inme bhi path exclude path select kar skte ho
                .order(3);

        registry.addInterceptor(authorizationInterceptor)
                .order(2);
    }
}
