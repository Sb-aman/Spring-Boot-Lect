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

    // 1st designator execution

    // ye execution --> method level h
//    @Before("execution(String aman.example.apoIntroductionDemo.service.StudentService.getStudent(..))") // (..) iska matlab h ki zero ya one ya more kitne bhi parameter leta h uske liye
//@Before("execution(String aman.example.apoIntroductionDemo.service.StudentService.getStudent(*))") // ye wildcard h pattern (sql) jaisa hi behaviour means( koi ek parameter wala method)
//@Before("execution(* aman.example.apoIntroductionDemo.service.StudentService.getStudent(*))")// iska means koi bhi ek parameter wala method kisi bhi return type ka
//@Before("execution(* aman.example.apoIntroductionDemo.service.StudentService.*(*))")// iska means koi bhi method jo StudentService ke andar h
//@Before("execution(* aman.example.apoIntroductionDemo.service.*.*(*))")// iska means koi bhi class jo service package ke andar h . Lekin subpackage ke liye nhi h uske liye dusra wildcard h
//@Before("execution(* aman.example.apoIntroductionDemo.service.*.*(* ,* ))")// iska matlab h two parameter wale
//@Before("execution(* aman.example.apoIntroductionDemo.service.*.*(*,int))") // ye first kuch bhi ho second int hi hona chahiye

    //@Before("execution(* aman.example.apoIntroductionDemo.service..*(*))") // ab isme service ke bad  (..) iska matlab service package me koi bhi Subpackage
    // ho ya koi bhi class sbke liye . Phir * means koi bhi method ho phir * means koi bhi ek parameter ke liye

    //@Before("execution(* *(..))")  // iska matlab koi bhi package , subpkg , class , ya method jisme zero ya one ya more parameter ho usko use karne ke liye ready hu
     /*
     lekin abhi aise likhoge to code fta jayega kyunki  @Before("execution(* *(..))") iska matlab sare pkg , subpkg lekin spring boot ke sare method ko to intercept nhi kar skte isliye code fat jayega
     to kya karna h ki
     main pkg ka name likh lena h
     jaise  aman.example.apoIntroductionDemo ab iske andar jitne bhi pkg,subpkg , class , koi bhi method ho jo koi bhi parameter leti ho
     usko ye intercept karega
      */
//    @Before("execution(String aman.example.apoIntroductionDemo.service.StudentService.getStudent(..))")


    // 2nd designator within

//    @Before("within(aman.example.apoIntroductionDemo.service.StudentService)") // within bhi same kam karta h
    // lekin  CLASS LEVEL me karta h to iska matlab StudentService ke andar jitne bhi method h koi bhi parameter ke sath sab ko intercept kar dega


    /*
    @Before("within(aman.example.apoIntroductionDemo.service..*)")// iska means wahi service pkg ke andar koi subpkg ye method sab me useful
    public void logBeforeMethod(){
        System.out.println("Method intercepted");
//    }

     */


    // 3rd designator @annotation
    /*
    @Around("@annotation(jdk.jfr.Timestamp)") // To ye bhi METHOD LEVEL h annotation ka use karke apan ko is method me kya kam karna h wo sab kar skte h
    public void logBeforeMethod() {
        System.out.println("Method intercepted");
    }

     */


    // 4th designator Bean

//    @Before("bean(studentService)")
    /*
      to iska matlab h ki bean means component , service , ya configuration in sbka mtlab h bean hi h jisko ioc container handle karta h
     to jisko bhi intercept karwana h usko bean ke andar dedo  yad rakhna (only Subsequent letter capital)
     to jaise studentService h means is class ke koi bhi method sbko intercept karna
     */

//    @Before("bean(studentService) || bean(studentController)") // to yha logical operation bhi perform karwa skte ho



//    @Before("within(aman.example.apoIntroductionDemo.service..*)"
//                          +  "&&" + "execution(public * *(..)") // to yha pe or , not bhi use kar skte ho
    // Ab tum chahte ho ki bar bar ye use na karna pade to Pointcut ka use karo

    /*
    @Before("aman.example.apoIntroductionDemo.aspect.ApplicationPointcuts.publicServiceMethod()") // isse kam ho jayega
    public void logBeforeMethod(){
        System.out.println("Method intercepted");
    }

     */

    // ye designator args method level h
//    @Before("args(aman.example.apoIntroductionDemo.dto.Student)") // means ye jo bhi method ye argument legi uske liye ye work karega
   // to abhi is ko run karne par error aayega kyunki spring me bahut sare honge jo is tarah ka Object lete honge isliye

//    @Before("args(aman.example.apoIntroductionDemo.dto.Student)" +
//            "&&" +
//              "within(aman.example.apoIntroductionDemo.service..*)")// to iska matlab ki seivce pkg ke andar koi bhi Student argument lene wala method uske liye work karna

 @Before("this(aman.example.apoIntroductionDemo.service.StudentService)")// to SS ke andar jitne bhi method h sbko intercept karega
    public void logBeforeMethod(){
        System.out.println("Method intercepted");
    }
}