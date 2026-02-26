package org.example.maven1.service;



import org.example.maven1.exception.BookNotFoundException;
import org.example.maven1.model.Book;
import org.example.maven1.repository.BookJPARepository;

import org.springframework.data.domain.Page;

import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;


import java.util.List;

@Service
public class BookService {

    private final BookJPARepository bookJPARepository;

    public BookService(BookJPARepository bookJPARepository) {
        this.bookJPARepository = bookJPARepository;
    }

    public Book createBook(Book book) {
        return bookJPARepository.save(book);
    }

    public Book getBook(Long id) {
        return bookJPARepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));
    }
    public List<Book> getAllBooks(){
        return bookJPARepository.findAll();
    }

    //using pagination
    public Page<Book> getBooks(Pageable pageable){
        return bookJPARepository.findAll(pageable);
    }

    public List<Book> searchByAuthor(String name){
        return bookJPARepository.findByAuthorContainingIgnoreCase(name);
    }

    public void deleteBook(Long id){
        if(!bookJPARepository.existsById(id)){
            throw new BookNotFoundException("Book not found with id. " + id);
        }
        bookJPARepository.deleteById(id);
        return;
    }

    public Book updateBook(Long id, Book book){

        Book existingBook = bookJPARepository.findById(id).orElseThrow(() -> new BookNotFoundException("book does not exist with id." + id));

        existingBook.setAuthor(book.getAuthor());
        existingBook.setTitle(book.getTitle());

        return bookJPARepository.save(existingBook);
    }

    //leaning transaction
//    public void createTwoBook(Book b1, Book b2){
//        bookJPARepository.save(b1);
//
//        if(true){
//            throw new RuntimeException("forcing rolback");
//        }
//
//        bookJPARepository.save(b2);
//    }
}
