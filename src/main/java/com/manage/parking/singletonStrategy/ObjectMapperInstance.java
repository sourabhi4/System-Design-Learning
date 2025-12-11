package com.manage.parking.singletonStrategy;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.ObjectMapper;

@Configuration
public class ObjectMapperInstance {
    @Bean
    public ObjectMapper getInstanceObjectMapper() {
        return new ObjectMapper();
    }
}
