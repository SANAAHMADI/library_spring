
package com.sana;

import com.sana.config.AppConfig;
import com.sana.libraryConsoleMenu.LibraryMenu;

import java.util.Scanner;

import com.sana.util.StorageTypeSelector;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class LibraryApplication {

    static void main() {

        Scanner scanner = new Scanner(System.in);

        StorageTypeSelector selector = new StorageTypeSelector();

        String profile = selector.selectStorageType(scanner);

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext()) {

            context.getEnvironment().setActiveProfiles(profile);

            context.registerBean(Scanner.class, () -> scanner);

            context.register(AppConfig.class);

            context.refresh();

            LibraryMenu menu = context.getBean(LibraryMenu.class);

            menu.start();
        }
    }
}
