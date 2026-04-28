package com.vintoniak.model;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private String language;
    private String publisher;

    @Column(name = "published_date")

    private String publishedDate;
    private String description;
    private String category;
    private BigDecimal price;

    @Column(name = "photo_url")
    private String photoUrl;

}
