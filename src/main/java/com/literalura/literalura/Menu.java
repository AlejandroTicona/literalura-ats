package com.literalura.literalura;

import com.literalura.literalura.entities.Author;
import com.literalura.literalura.entities.Book;
import java.util.List;
import java.util.Scanner;
import com.literalura.literalura.services.BookService;

public class Menu {
  private Scanner scanner = new Scanner(System.in);
  private final BookService bookService;

  public Menu(BookService bookService) {
    this.bookService = bookService;
  }

  public void showMenu() {

    while (true) {
      System.out.println("""
          -----LITERALURA-----
          1 - Busca libro por titulo
          2 - Lista todos los libros
          3 - Lista todos los autores
          4 - Busca libros por autor
          5 - Muestra los detalles de libro
          0 - Salir
          --------------------
          """);

      String input = scanner.nextLine();
      int option;

      try {
        option = Integer.parseInt(input);
      } catch (NumberFormatException e) {
        System.out.println("Please enter a valid number.");
        continue;
      }

      switch (option) {
        case 1 -> searchBook();
        case 2 -> listBooks();
        case 3 -> listAuthors();
        case 4 -> searchBooksByAuthor();
        case 5 -> showBookDetails();
        case 0 -> System.exit(0);
        default -> System.out.println("Invalid option, try again.");
      }
    }
  }

  private void searchBook() {
    System.out.println("Enter book title:");
    String title = scanner.nextLine();
    try {
      bookService.searchAndSaveBook(title);
      System.out.println("Search complete and saved to DB.");
    } catch (Exception e) {
      System.out.println("Error searching book: " + e.getMessage());
    }
  }

  private void listBooks() {
    List<Book> books = bookService.listBooks();
    if (books.isEmpty()) {
      System.out.println("No books found.");
    } else {
      books.forEach(b -> System.out.println("- " + b.getTitle()));
    }
  }

  private void listAuthors() {
    List<Author> authors = bookService.listAuthors();
    if (authors.isEmpty()) {
      System.out.println("No authors found.");
    } else {
      authors.forEach(a -> System.out.println("- " + a.getName()));
    }
  }

  private void searchBooksByAuthor() {
    System.out.println("Enter author name:");
    String authorName = scanner.nextLine();
    var books = bookService.listBooksByAuthor(authorName);
    if (books.isEmpty()) System.out.println("No books found for this author.");
    else books.forEach(b -> System.out.println("- " + b.getTitle()));
  }

  private void showBookDetails() {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter book title: ");
    String title = scanner.nextLine();

    List<Book> books = bookService.getBooksByTitle(title);
    if (books.isEmpty()) {
      System.out.println("No books found for this title.");
    } else {
      for (Book book : books) {
        System.out.println(book.getTitle() + " - Download count: " + book.getDownloadCount());
        book.getAuthors().forEach(a -> System.out.println("  Author: " + a.getName()));
      }
    }
  }
}
