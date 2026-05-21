package graph2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* graph2.builder.*.*(..)) || execution(* graph2.strategy.*.*(..))")
    public void logBeanMethods(JoinPoint joinPoint) {

        String className =
                joinPoint.getTarget()
                        .getClass()
                        .getSimpleName();

        String methodName =
                joinPoint.getSignature()
                        .getName();

        Object[] args =
                joinPoint.getArgs();

        System.out.println(
                "[AOP] Вызван метод бина: "
                        + className
                        + "."
                        + methodName
        );

        System.out.println(
                "[AOP] Параметры: "
                        + Arrays.toString(args)
        );
    }
}