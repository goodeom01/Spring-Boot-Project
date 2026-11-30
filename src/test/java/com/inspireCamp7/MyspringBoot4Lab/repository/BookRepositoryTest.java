package com.inspireCamp7.MyspringBoot4Lab.repository;

import com.inspireCamp7.MyspringBoot4Lab.entity.Book;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
class
BookRepositoryTest {
    @Autowired
    BookRepository bookRepository;

    //given when then
    @Test
    void testCreateBook() {
        //given
        Book book = new Book();
        book.setTitle("스프링 부트 입문");
        book.setAuthor("홍길동");
        book.setIsbn("9788956746425");
        book.setPrice(30000);
        book.setPublishDate(LocalDate.of(2025, 5, 7));
//        Book book2 = new Book();
//        book2.setTitle("JPA 프로그래밍");
//        book2.setAuthor("박둘리");
//        book2.setIsbn("9788956746432");
//        book2.setPrice(35000);
//        book2.setPublishDate(LocalDate.of(2025, 4, 30));
        //when
        Book savedBook = bookRepository.save(book);
        //then
        assertThat(savedBook).isNotNull();
        assertThat(savedBook.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(savedBook.getAuthor()).isEqualTo("홍길동");
        assertThat(savedBook.getIsbn()).isEqualTo("9788956746425");
        assertThat(savedBook.getPrice()).isEqualTo(30000);
        assertThat(savedBook.getPublishDate()).isEqualTo(LocalDate.of(2025, 5, 7));
    }

    @Test
    void testFindByIsbn() {
        Book book = bookRepository.findByIsbn("9788956746425")
                .orElseGet(() -> new Book());
        assertThat(book.getAuthor()).isNotNull();
        assertThat(book.getTitle()).isEqualTo("스프링 부트 입문");
    }

    @Test
    void testFindByAuthor() {
        List<Book> books = bookRepository.findByAuthor("홍길동");
        assertThat(books).isNotNull();
        assertThat(books.size()).isEqualTo(1);
        for (Book book : books) {
            assertThat(book.getIsbn()).isEqualTo("9788956746425");
        }
    }

    @Test
    @Transactional
    void testUpdateBook() {
        Book book = bookRepository.findByIsbn("9788956746425")
                .orElseGet(() -> new Book());

        book.setTitle("다른 책");
        Book saved = bookRepository.save(book);

        assertThat(saved).isNotNull();
        assertThat(saved.getIsbn()).isEqualTo("9788956746425");
        assertThat(saved.getTitle()).isEqualTo("다른 책");
    }

    @Test
    @Transactional
    void testDeleteBook() {
        Book book = bookRepository.findByIsbn("9788956746425")
                .orElseGet(() -> new Book());
        bookRepository.delete(book);

        assertThat(bookRepository.findByIsbn("9788956746425")).isEmpty();
    }
}