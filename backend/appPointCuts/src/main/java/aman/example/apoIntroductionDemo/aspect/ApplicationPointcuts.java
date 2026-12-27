package aman.example.apoIntroductionDemo.aspect;

import org.aspectj.lang.annotation.Pointcut;

public class ApplicationPointcuts {

    @Pointcut("within(aman.example.apoIntroductionDemo.service..*)"
            +  "&&" + "execution(public * *(..)") // to ab tum ise @Around , @After kisi me bhi use karo
    public void logPublicServiceMethod(){ // ye ek compile time method  h
        // empty body hi hoti h is method ki
    }

    @Pointcut("within(in.strikes.aopDemo.service..*)") // ye sare service class , uske method ke liye
    public void serviceLayer() {
        // empty body
    }

    @Pointcut("execution(public * * (..))") // ye sare public method ke liye
    public void publicMethod() {
        // empty body
    }

    @Pointcut("serviceLayer() && publicMethod()") // ye service aur public method sbke liye
    public void publicServiceMethod() {
        // empty body
    }

    @Pointcut("execution(* *.get* (..))") // ye koi bhi getter method ke liye
    public void getterMethod() {
        // empty body
    }
}
