
package com.tqfit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.tqfit", "controller", "model", "view"})
public class TqfitApplication {

    public static void main(String[] args) {
        SpringApplication.run(TqfitApplication.class, args);
    }
}

