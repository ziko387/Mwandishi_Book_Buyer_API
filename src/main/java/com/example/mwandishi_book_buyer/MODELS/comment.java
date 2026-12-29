package com.example.mwandishi_book_buyer.MODELS;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "Comments")
public class comment {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)

    private  Long id;
    private String Comment_text;
    private final LocalDate time_for_comment =LocalDate.now();
}
