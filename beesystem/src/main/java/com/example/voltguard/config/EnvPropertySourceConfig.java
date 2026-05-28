package com.example.voltguard.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource(
        value = {
                "file:../beesystem/.env",
                "file:.env"
        },
        ignoreResourceNotFound = true)
public class EnvPropertySourceConfig {
}
