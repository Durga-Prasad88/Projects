
package com.example.demo.aspect;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import java.util.Arrays;
import org.aspectj.lang.annotation.Aspect;

@Aspect
@Component
public class AspectClass {
    @Before("execution(* com.example.demo.controller.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("➡️ Executing: " + joinPoint.getSignature().getName() +
                           " | Args: " + Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "execution(* com.example.demo.controller.*.*(..))", returning = "result")
    public void logAfter(JoinPoint joinPoint, Object result) {
        System.out.println("✅ Completed: " + joinPoint.getSignature().getName() +
                           " | Result: " + result);
    }
}
