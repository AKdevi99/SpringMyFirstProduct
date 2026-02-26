package org.example.maven1.repository;

import org.example.maven1.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookJPARepository extends JpaRepository<Book,Long> {

    List<Book> findByAuthorContainingIgnoreCase(String author);

}
