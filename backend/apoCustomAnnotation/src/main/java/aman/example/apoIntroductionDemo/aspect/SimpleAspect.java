
package aman.example.apoIntroductionDemo.aspect;

import aman.example.apoIntroductionDemo.annotation.TrackExecutionTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SimpleAspect {
//      @Before("execution(String aman.example.apoIntroductionDemo.service.StudentService.getMethod(..))")
//    @Before("@annotation(aman.example.apoIntroductionDemo.annotation.TrackExecutionTime)")
//        public void logBeforeMethod(){
//            System.out.println("Method intercepted");
//        }

//    @Around("@annotation(aman.example.apoIntroductionDemo.annotation.TrackExecutionTime)")
    // alt way of annotation
@Around("@annotation(trackExecutionTime)") // binding annotation
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint
                          , TrackExecutionTime trackExecutionTime) // dono same hone chahiye
                    throws Throwable {
               long start = System.currentTimeMillis();
               try {
                   return joinPoint.proceed();
               }
               finally {
                   long end = System.currentTimeMillis();
                   long duration = end - start;
                   String operation = trackExecutionTime.operation();

                   if(operation.isBlank()) {
                       operation = joinPoint.getSignature().getName();
                   }

                   long warningThreshold = trackExecutionTime.warnAfter();

                   if(duration >= warningThreshold) {
                       System.out.println("SLOW OPERATION ALERT : " +
                               "Time Taken by " +
                               operation  + ": " + duration);
                   }
                   else {
                       System.out.println(
                               "Time Taken by " + operation  + ": " + duration);
                   }
               }
             }
           }
