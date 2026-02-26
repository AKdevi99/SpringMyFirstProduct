package org.example.maven1.controller;
import jakarta.validation.Valid;
import org.example.maven1.model.Book;
import org.example.maven1.service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Pageable;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api")
public class HelloController {

    private final BookService bookService;

    public HelloController(BookService bs){
        this.bookService = bs;
    }

    @GetMapping("/hello")
    public String sayHello(){
        return "Hello world!";
    }

    @GetMapping("/book/search")
    public List<Book> searchByAuthor(@RequestParam String name){
        return bookService.searchByAuthor(name);
    }
    //GET /api/book/paged?page=0&size=2
    @GetMapping("/book/paged")
    public Page<Book> getBooks(Pageable pageable){
        return bookService.getBooks(pageable);

    }

    @GetMapping("/book/{id}")
    public Book getBook(@PathVariable Long id){
        return bookService.getBook(id);
    }

    @GetMapping("/book")
    public List<Book> getAllBook(){
        return bookService.getAllBooks();
    }


    @PostMapping("/book")
    public ResponseEntity<Book> createBook(@Valid @RequestBody Book book){
        Book savedBook = bookService.createBook(book);

        URI location = URI.create("/api/book/" + savedBook.getId());

        return ResponseEntity.created(location).body(savedBook);

    }


// testing transaction
//    @PostMapping("/book/test-transaction")
//    public ResponseEntity<String> testTransaction() {
//
//        Book b1 = new Book("Book A", "Author A");
//        Book b2 = new Book("Book B", "Author B");
//
//        bookService.createTwoBook(b1,b2);
//
//        return ResponseEntity.ok("Done");
//    }

    @PutMapping("/book/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book){
        Book updatedBook = bookService.updateBook(id,book);
        return ResponseEntity.ok(updatedBook);
    }

    @DeleteMapping("/book/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
         bookService.deleteBook(id);
         return ResponseEntity.noContent().build();
    }

}
