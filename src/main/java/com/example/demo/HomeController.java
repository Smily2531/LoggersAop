package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

    @RequestMapping("/aop")
    @ResponseBody()
    public String disp() {
        logger.info("welcome");
        return "welcome to cse AOP";
    }
}

//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.ResponseBody;
//
//@Controller
//
//public class HomeController {
//	@RequestMapping("/aop")
//	@ResponseBody()
//	public String disp() {
//		System.out.println("welcome");
//		return "welcome to cse AOP";
//	}
//
//}
