package org.example.maven1.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "title cannot be blank")
    @Size(min = 2, max = 100, message = "Title must be between 2 and 100 characters")
    private String title;

    @Column(nullable = false)
    @NotBlank(message = "author cannot be blank")
    @Size(min = 2, max = 60, message = "Author must be between 2 and 60 characters")
    private String author;

    public Book(String title,String author){
        this.title = title;
        this.author = author;

    }

    public Book(){

    }

    public String getAuthor() {
        return author;
    }

    public String getTitle(){
        return title;
    }

    public void setAuthor(String author){
        this.author = author;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public Long getId(){
        return  this.id;
    }

    public void setId(Long id){
        this.id = id;
    }


}
