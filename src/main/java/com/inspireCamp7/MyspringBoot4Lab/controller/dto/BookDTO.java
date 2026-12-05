package com.inspireCamp7.MyspringBoot4Lab.controller.dto;

import com.inspireCamp7.MyspringBoot4Lab.entity.Book;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;

import java.time.LocalDate;

public class BookDTO {

    @Data
    public static class BookCreateRequest {
        @NotBlank
        private String title;
        @NotBlank
        private String author;
        @NotBlank
        private String isbn;
        @NotNull
        @Min(1)
        private Integer price;
        private LocalDate publishDate;

        public Book toEntity() {
            return Book.builder()
                    .title(title)
                    .author(author)
                    .isbn(isbn)
                    .price(price)
                    .publishDate(publishDate)
                    .build();
        }
    }

    @Data
    public static class BookUpdateRequest {
        @NotNull
        @Min(1)
        private Integer price;
        @NotNull
        private String title;
        @NotNull
        private String author;
        private LocalDate publishDate;
    }


    @Builder
    @Getter
    public static class BookResponse {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;

        public static BookResponse from(Book book) {
            return BookResponse.builder()
                    .id(book.getId())
                    .title(book.getTitle())
                    .author(book.getAuthor())
                    .isbn(book.getIsbn())
                    .price(book.getPrice())
                    .publishDate(book.getPublishDate())
                    .build();
        }
    }


}
