package com.cfs.SecuritySpring.Config;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

import java.net.http.HttpClient;

@Configuration
@EnableWebSecurity
public class security {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity https){

        https.authorizeHttpRequests( auth -> auth
                .requestMatchers("/","/contactUs", "/about").permitAll()
                .requestMatchers("/transfer","/admin").authenticated()
        ).httpBasic(Customizer.withDefaults());
        return https.build();
    }
}
