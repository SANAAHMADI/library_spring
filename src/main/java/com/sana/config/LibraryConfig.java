
package com.sana.config;

import com.sana.util.LibraryIdGenerator;
import com.sana.exception.LibraryExceptionHandler;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LibraryConfig {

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

    @Bean
    public LibraryExceptionHandler libraryExceptionHandler() {
        return new LibraryExceptionHandler();
    }
}
