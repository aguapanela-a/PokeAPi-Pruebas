package com.acm.taller2_acm.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;


@Configuration
public class Config {

    @Bean
    public WebClient apiExterna(){
        return WebClient.builder().
                baseUrl("https://pokeapi.co/api/v2").
                codecs(configurer -> configurer
                        .defaultCodecs()
                        .maxInMemorySize(1024 * 1024))
                .build();
    }

}
