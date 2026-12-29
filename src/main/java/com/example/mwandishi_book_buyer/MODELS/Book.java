package com.example.mwandishi_book_buyer.MODELS;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;
import java.util.UUID;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Book_Mwandishi")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private  String Title;
    private String year_of_publish;
    private  String Author;
    private final LocalDate Published_at=LocalDate.now();
    private String Upload_book;
    private String image1;
    private String image2;
    private String image3;
    private String image4;
    private String summary_of_the_book;
}
