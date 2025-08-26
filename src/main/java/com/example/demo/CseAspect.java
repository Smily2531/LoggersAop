package com.example.demo;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class CseAspect {

    private static final Logger logger = LoggerFactory.getLogger(CseAspect.class);

    @Pointcut("execution(* com.example.demo.*.*(..))")
    public void p1() {}

    @Before("p1()")
    public void rocks() {
        logger.info("THIS IS BEFORE ADVICE");
    }

    @After("p1()")
    public void rock1() {
        logger.info("THIS IS AFTER ADVICE");
    }
}

//
//import org.aspectj.lang.annotation.After;
//import org.aspectj.lang.annotation.Aspect;
//import org.aspectj.lang.annotation.Before;
//import org.aspectj.lang.annotation.Pointcut;
//import org.springframework.stereotype.Component;
//
//@Aspect
//@Component
//public class CseAspect {
//@Pointcut("execution(* com.example.demo.*.*(..))")
//public void p1() {
//	
//}
//@Before("p1()")
//public void rocks() {
//	System.out.println("THIS IS BEFORE ADVICE");
//}
//@After("p1()")
//public void rock1() {
//	System.out.println("THIS IS AFTER ADVICE");
//}
//
//}
//
