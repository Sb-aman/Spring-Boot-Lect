package aman.example.interceptorDemo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class LoggingInterceptor implements HandlerInterceptor {
    long timeGet = System.currentTimeMillis();

    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        /*
        HandlerMethod handlerMethod = (HandlerMethod) handler;
        String controllerName = handlerMethod.getBean().getClass().getName();
        String methodName = handlerMethod.getMethod().getName();

        System.out.println("pre handle called");
        System.out.println("controllerName: " + controllerName);
        System.out.println("methodName: " + methodName);

        // otherwise
         */
        /*
        if (handler instanceof HandlerMethod handlerMethod) {
            String controllerName = handlerMethod.getBean().getClass().getName();
            String methodName = handlerMethod.getMethod().getName();

            System.out.println("pre handle called");
            System.out.println("controllerName: " + controllerName);
            System.out.println("methodName: " + methodName);
        }
                 */  // ye sab kuch karne ki need nhi h
        System.out.println("Incoming request________________");
        System.out.println("HTTP Method: " + request.getMethod());
        System.out.println("Request URI: " + request.getRequestURI());
        System.out.println("RequestParameter: " + request.getQueryString());
        System.out.println("Client IP: " + request.getRemoteAddr());
        System.out.println("Token Header: " +  request.getHeader("token"));

        if (handler instanceof HandlerMethod method) {
            System.out.println("controller: " +  method.getBeanType().getName());
            System.out.println("method: " +  method.getMethod().getName());
        }
         return true; // is true ka means h ki kam khtm hone ke bad aage forward kar dena
    }

    /*
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {

        System.out.println("post handle called");
    } // ye controller ke bad call hota h
*/
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {

        System.out.println("responseStatus: " + response.getStatus());
        long finalTime = System.currentTimeMillis()-timeGet;
        System.out.println("finalTime: " + finalTime + "ms");
    }

}
