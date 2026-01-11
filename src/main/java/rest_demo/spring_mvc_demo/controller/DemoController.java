package rest_demo.spring_mvc_demo.controller;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class DemoController {

    @PostConstruct
    public void init(){
        System.out.println("PostConstruct method called");
    }

    @PreDestroy
    public void destroy(){
        System.out.println("PreDestroy method called");
    }

    public void test(){
        System.out.println("Test method called");
    }

}
