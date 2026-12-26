package com.sana.config;

import com.sana.util.LibraryIdGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;

@Configuration
@PropertySource("classpath:application.properties")
public class LibraryConfig {

    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        return new PropertySourcesPlaceholderConfigurer();
    }

    @Bean("bookIdGenerator")
    public LibraryIdGenerator bookIdGenerator() {
        return new LibraryIdGenerator(1);
    }

    @Bean("memberIdGenerator")
    public LibraryIdGenerator memberIdGenerator() {
        return new LibraryIdGenerator(1);
    }

    @Bean("borrowIdGenerator")
    public LibraryIdGenerator borrowIdGenerator() {
        return new LibraryIdGenerator(1);
    }
}