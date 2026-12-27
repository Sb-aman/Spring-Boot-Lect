package aman.example.apoIntroductionDemo.aspect;

import aman.example.apoIntroductionDemo.dto.Student;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

// ye ek (INTERCEPT) PROXY HOTE H ISME EK  Pointcut hote h aur EK  advice
@Component
@Aspect
public class LoggingAspect {

    /*
    @Before("execution(String aman.example.apoIntroductionDemo.service.StudentService.createStudent(..))")
    public void logBeforeMethod() {
        System.out.println("student is going to be saved");

//        boolean allowed = false;
//        if(!allowed) {
//            throw new RuntimeException("not allowed");
//        }
    }

     */
    /*
        @AfterReturning("execution(String aman.example.apoIntroductionDemo.service.StudentService.createStudent(..))")
        public void logAfterReturningMethod() {
            System.out.println("logafterreturning method call");
        }

     */

    /*

     @AfterReturning(
         value=  "execution" +
            "(String aman.example.apoIntroductionDemo.service.StudentService.createStudent(..))",
      returning = "result") // **
                   */
    /*
     public void logAfterThrowingMethod(String result) // ye aur ** dono same name hone chahiye
    {
        System.out.println("target method returned: " + result);
    }
      */

    /*
            @AfterReturning(
            value=  "execution" +
                    "(* aman.example.apoIntroductionDemo.service.StudentService.createStudent(..))",
            returning = "result") // yha apan ne * aur .. ka use kiya h

    public void logAfterThrowingMethod(Student result) // ye aur ** dono same name hone chahiye
    {
//        System.out.println("target method returned: " + result);
        result.setAge(48);
        result.setName("mridul");
    }

     */

    /*
    @AfterThrowing(
            value=  "execution" +
                    "(* aman.example.apoIntroductionDemo.service.StudentService.createStudent(..))",
            throwing = "exception")
    public void logAfterThrowingMethod(Throwable exception) {
        System.out.println("Exception type: " + exception.getClass().getName());
        System.out.println("Exception message: " + exception.getMessage());

    }
     */


    /*
    @AfterThrowing(
            value=  "execution" +
                    "(* aman.example.apoIntroductionDemo.service.StudentService.createStudent(..))")
    public void logAfterThrowingMethod() {
        System.out.println("logAfterThrowingMethod executed");
    }
         */


    /*
    @Around(
            value=  "execution" +
                    "(* aman.example.apoIntroductionDemo.service.StudentService.createStudent(..))")
    public Student logAroundMethod(ProceedingJoinPoint joinPoint) throws Throwable {
//        System.out.println("Before logAroundMethod executed");
//        Student student = (Student) joinPoint.proceed();
//        System.out.println("After logAroundMethod executed");

        System.out.println("starting : " + joinPoint.getSignature().getName());
        try {
        Student result = (Student) joinPoint.proceed();
            System.out.println("execution successful");
            return result;
        }
        catch (Exception e) {
            System.out.println("execution failed " +  e.getMessage() );
            throw e;
//            return null; // ye isse kya hoga ki exception consume ho jayegi wo controller tak pahunche gi hi nhi
        }

        finally {
            System.out.println("execution completed");
        }
    }

     */
    @Around(
            value=  "execution" +
                    "(* aman.example.apoIntroductionDemo.service.StudentService.dummyMethod(..))")
    public Object logAroundMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] arr =  joinPoint.getArgs();
//
       String originalString = (String) arr[0];

       String modifiedString = originalString.toUpperCase();

       Object[] modifiedArr = {
               modifiedString
       };
//        return joinPoint.proceed(modifiedArr);

        // ****** YA TO KUCH ADD BHI KAR SKTE HO ******
       String returnType = (String) joinPoint.proceed(modifiedArr);

       returnType = returnType + " : String Intercepted";

       return returnType;


        // ****** MULTIPLE TIME CALL KAR SKTE HO *********
//        Object return1 = joinPoint.proceed();
//
//        System.out.println("Intercepted request calliong again");
//
//        Object return2 = joinPoint.proceed();
//
//        return return2;
    }

}