
package com.sana;

import com.sana.config.AppConfig;
import com.sana.exception.LibraryExceptionHandler;
import com.sana.libraryConsoleMenu.LibraryMenu;
import com.sana.service.BookService;
import com.sana.service.MemberService;
import com.sana.service.BorrowService;

import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class LibraryApplication {

    static void main() {

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Library Management System");
            System.out.println("Spring Core Context Started Successfully!");

            LibraryMenu libraryMenu = new LibraryMenu(
                    scanner,
                    context.getBean(BookService.class),
                    context.getBean(MemberService.class),
                    context.getBean(BorrowService.class),
                    context.getBean(LibraryExceptionHandler.class)
            );

            libraryMenu.start();
        }
    }
}
