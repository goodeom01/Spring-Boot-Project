package com.inspireCamp7.MyspringBoot4Lab;

import com.inspireCamp7.MyspringBoot4Lab.entity.Book;
import com.inspireCamp7.MyspringBoot4Lab.exception.BusinessException;
import com.inspireCamp7.MyspringBoot4Lab.repository.BookRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookRestController {
    private final BookRepository bookRepository;

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        Book saved = bookRepository.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));

        return ResponseEntity.ok(book);
    }

    @GetMapping("/isbn/{isbn}/")
    public ResponseEntity<Book> getBooksByIsbn(@PathVariable String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));

        return ResponseEntity.ok(book);
    }

    @PutMapping("{id}")
    @Transactional
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) {
        Book bookById = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));

        bookById.setIsbn(book.getIsbn());
        bookById.setTitle(book.getTitle());
        bookById.setAuthor(book.getAuthor());
        bookById.setPrice(book.getPrice());

        return ResponseEntity.ok(bookRepository.save(bookById));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));
        bookRepository.delete(book);

        return ResponseEntity.ok().build();
    }

}
