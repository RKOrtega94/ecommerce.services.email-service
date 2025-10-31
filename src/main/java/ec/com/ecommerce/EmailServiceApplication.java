package ec.com.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@EnableDiscoveryClient
@SpringBootApplication
@ComponentScan(basePackages = {//
        "ec.com.ecommerce", //
        "ec.com.ecommerce.config", //
        "ec.com.ecommerce.grpc_lib.commons", //
        "ec.com.ecommerce.grpc_lib.email", //
})
public class EmailServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmailServiceApplication.class, args);
    }
}
