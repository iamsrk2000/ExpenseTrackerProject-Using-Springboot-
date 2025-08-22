package com.ashokit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("com.ashokit.repo")
@EntityScan("com.ashokit.entity")
public class ExpenseTrackerProjectOwnApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExpenseTrackerProjectOwnApplication.class, args);
    }
}
