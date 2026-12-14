package com.user.demo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import com.user.demo.dto.ErrorResponseDto;

@Aspect
@Component
public class AuditAspect {

    @AfterReturning(pointcut = "execution(* com.user.demo.service.UserService.changeStatus(..))", returning = "result")
    public void audit(JoinPoint joinPoint, Object result) {
        if (result instanceof ErrorResponseDto) {
            return;
        }
        Object[] args = joinPoint.getArgs();
        System.out.println("AUDIT: admin " + args[2] + " set user " + args[0] + " active=" + args[1]);
    }
}
