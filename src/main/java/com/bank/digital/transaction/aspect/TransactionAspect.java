package com.bank.digital.transaction.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class TransactionAspect {
    // Can thiệp trước khi phương thức được gọi để lấy thời gian bắt đầu
    // Can thiệp sau khi phương thúc hoàn thành để lấy thời gian kết thúc
    // Trừ thời gian => kết quả cần tính
    @Around("execution(* com.bank.digital.transaction.service.*.*(..))")
    public Object processTimingMethod(ProceedingJoinPoint joinPoint) {
        // phương thức đang được gọi
        String methodName = joinPoint.getSignature().getName();
        long startTime = System.currentTimeMillis();
        // chạy phương thúc
        Object rs;
        try {
            rs = joinPoint.proceed();
        } catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
        long duration = System.currentTimeMillis() - startTime;
        System.out.println("Method " + methodName + " executed in " + duration + " ms");
        return rs;
    }
}
