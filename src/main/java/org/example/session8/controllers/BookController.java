package org.example.session8.controllers;


import lombok.RequiredArgsConstructor;
import org.example.session8.dto.request.BookCreateDTO;
import org.example.session8.dto.respone.ApiResponse;
import org.example.session8.entities.Book;
import org.example.session8.services.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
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
}
