package com.programming.techie.inventoryservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.TimeZone;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        // FORCE UTC TIMEZONE (Fixes the "Asia/Calcutta" error)
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        SpringApplication.run(InventoryServiceApplication.class, args);
    }
}