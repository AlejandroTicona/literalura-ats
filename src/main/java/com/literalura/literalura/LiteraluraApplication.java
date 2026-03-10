package com.literalura.literalura;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.literalura.literalura.services.BookService;

@SpringBootApplication
public class LiteraluraApplication {

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Bean
	CommandLineRunner runApp(BookService bookService) {
		return args -> {
			Menu menu = new Menu(bookService);
			menu.showMenu();
		};
	}
}
