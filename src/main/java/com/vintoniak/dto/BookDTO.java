package com.vintoniak.dto;
import com.vintoniak.model.Book;
import lombok.*;

import java.math.BigDecimal;

@Getter @Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookDTO {
    private Long id;

    private String title;
    private String author;
    private String language;
    private String publisher;
    private String publishedDate;
    private String description;
    private String category;
    private BigDecimal price;
    private String photoUrl;

    public static BookDTO toBookDTO(Book book) {
        return BookDTO.builder()
                .id(book.getId())
                .author(book.getAuthor())
                .description(book.getDescription())
                .language(book.getLanguage())
                .title(book.getTitle())
                .publishedDate(book.getPublishedDate())
                .price(book.getPrice())
                .category(book.getCategory())
                .publisher(book.getPublisher())
                .photoUrl(book.getPhotoUrl())
                .build();
    }
}
