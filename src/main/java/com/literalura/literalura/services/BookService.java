package com.literalura.literalura.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.literalura.literalura.ApiClient;
import com.literalura.literalura.dto.ApiResponseDTO;
import com.literalura.literalura.dto.BookDTO;
import com.literalura.literalura.entities.Author;
import com.literalura.literalura.entities.Book;
import java.util.List;
import org.springframework.stereotype.Service;
import com.literalura.literalura.repositories.AuthorRepository;
import com.literalura.literalura.repositories.BookRepository;

@Service
public class BookService {
  private final ApiClient apiClient;
  private final BookRepository bookRepository;
  private final AuthorRepository authorRepository;
  private final ObjectMapper objectMapper;

  public BookService(ApiClient apiClient, BookRepository bookRepository,
      AuthorRepository authorRepository, ObjectMapper objectMapper) {
    this.apiClient = apiClient;
    this.bookRepository = bookRepository;
    this.authorRepository = authorRepository;
    this.objectMapper = objectMapper;
  }

  // 1️⃣ Search book in API, save in DB
  public void searchAndSaveBook(String title) throws Exception {
    String json = apiClient.getBookData(title);
    ApiResponseDTO response = objectMapper.readValue(json, ApiResponseDTO.class);

    for (BookDTO bookDTO : response.results()) {

      // check if book already exists
      if (bookRepository.existsByTitle(bookDTO.title())) continue;

      // map authors
      List<Author> authors = bookDTO.authors().stream()
          .map(a -> authorRepository.findByName(a.name())
              .orElseGet(() -> {
                Author newAuthor = new Author(a.name(), a.birth_year(), a.death_year());
                return authorRepository.save(newAuthor);
              }))
          .toList();

      // map book
      Book book = new Book();
      book.setTitle(bookDTO.title());
      book.setAuthors(authors);

      bookRepository.save(book);
    }
  }

  // 2️⃣ List all stored books
  public List<Book> listBooks() {
    return bookRepository.findAll();
  }

  // 3️⃣ List all stored authors
  public List<Author> listAuthors() {
    return authorRepository.findAll();
  }

  public List<Book> listBooksByAuthor(String authorName) {
    return bookRepository.findByAuthorName(authorName);
  }

  public List<Book> getBooksByTitle(String title) {
    return bookRepository.findByTitleContaining(title);
  }
}
