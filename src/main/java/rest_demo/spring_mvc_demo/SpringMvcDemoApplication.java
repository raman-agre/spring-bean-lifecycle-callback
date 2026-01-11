package rest_demo.spring_mvc_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import rest_demo.spring_mvc_demo.controller.DemoController;

@SpringBootApplication
public class SpringMvcDemoApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringMvcDemoApplication.class, args);

		DemoController demoController = context.getBean(DemoController.class);

		demoController.test();
	}

}
