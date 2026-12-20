
package com.sana.config;

import com.sana.repository.BookRepository;
import com.sana.repository.MemberRepository;
import com.sana.repository.BorrowRepository;

import com.sana.repository.memory.InMemoryBookRepository;
import com.sana.repository.memory.InMemoryMemberRepository;
import com.sana.repository.memory.InMemoryBorrowRepository;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RepositoryConfig {

    @Bean
    public BookRepository bookRepository() {
        return new InMemoryBookRepository();
    }

    @Bean
    public MemberRepository memberRepository() {
        return new InMemoryMemberRepository();
    }

    @Bean
    public BorrowRepository borrowRepository() {
        return new InMemoryBorrowRepository();
    }
}
