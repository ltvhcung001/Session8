package org.example.session8.controllers;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.session8.dto.request.BookCreateDTO;
import org.example.session8.dto.request.BookUpdateStockDTO;
import org.example.session8.dto.respone.ApiResponse;
import org.example.session8.entities.Book;
import org.example.session8.services.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    private final JsonMapper.Builder builder;

    @PostMapping
    public ResponseEntity<ApiResponse<Book>> createBook(@ModelAttribute BookCreateDTO bookCreateDTO) throws IOException {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<Book>builder()
                        .success(true)
                        .message("Tạo mới sách thành công")
                        .data(bookService.createBook(bookCreateDTO))
                        .build()
        );
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Book>> updateBookStock(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO bookUpdateStockDTO) throws IOException {
        Book book = bookService.updateBook(id, bookUpdateStockDTO);
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<Book>builder()
                        .success(true)
                        .message("Cập nhật thông tin thành công")
                        .data(book)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Book book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }
}
