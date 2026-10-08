package Spring_boot.rest_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RestApiApplication {

	public static void main(String[] args) {
		System.out.println("Spring Boot REST API Application is starting...");
		SpringApplication.run(RestApiApplication.class, args);
		System.out.println("Appliation Ended...");
	}

}
