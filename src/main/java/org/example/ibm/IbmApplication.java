package org.example.ibm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
        "org.example.ibm",
        "controller",
        "service",
        "model",
        "dto"
})
@EnableJpaRepositories(basePackages = "model")
@EntityScan(basePackages = "model")
public class IbmApplication {

    public static void main(String[] args) {
        SpringApplication.run(IbmApplication.class, args);
    }

}
