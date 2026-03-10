package com.literalura.literalura.repositories;

import com.literalura.literalura.entities.Book;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookRepository extends JpaRepository<Book, Long> {
  boolean existsByTitle(String title);

  Optional<Book> findByTitle(String title);

  @Query("SELECT DISTINCT b FROM Book b JOIN b.authors a " +
      "WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :authorName, '%'))")
  List<Book> findByAuthorName(@Param("authorName") String authorName);

  @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :title, '%'))")
  List<Book> findByTitleContaining(@Param("title") String title);
}
