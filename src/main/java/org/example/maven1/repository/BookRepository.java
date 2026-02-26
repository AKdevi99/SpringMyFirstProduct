package org.example.maven1.repository;


import org.example.maven1.exception.BookNotFoundException;
import org.example.maven1.model.Book;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class BookRepository {

    private Map<Long, Book> storage = new HashMap<>();
    private Long idCounter = 1L;

    public Book save(Book book) {
        book.setId(idCounter);
        storage.put(idCounter, book);
        idCounter++;
        return book;
    }

    public Book findById(Long id) {
        Book book = storage.get(id);
        if (book == null) {
            throw new BookNotFoundException("Book not found with id: " + id);
        }
        return book;
    }

    public List<Book> findAll(){
        return new ArrayList<>(storage.values());
    }


    public void deleteById(Long id) {
        if (!storage.containsKey(id)) {
            throw new BookNotFoundException("Book not found with id: " + id);
        }
        storage.remove(id);
    }

    public Book update(Long id,Book book){
        if(!storage.containsKey(id)){
            throw new BookNotFoundException("Book not found with id: " + id);
        }
        book.setId(id);
        storage.put(id,book);
        return book;
    }

}
