package org.example.bai03_ss07.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {
    @Around("@annotation(org.example.bai03_ss07.annotation.RequiresOTP)")
    public Object verifyOtp(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();

        String otp = null;

        if (args.length > 0) {
            Object lastArg = args[args.length - 1];
            if (lastArg instanceof String) {
                otp = (String) lastArg;
            }
        }

        if (otp == null || otp.trim().isEmpty()) {
            throw new RuntimeException("OTP không được để trống");
        }

        if (!otp.equals("123456")) {
            throw new RuntimeException("OTP không hợp lệ");
        }

        System.out.println("Xác thực OTP thành công");
        return joinPoint.proceed();
    }
}