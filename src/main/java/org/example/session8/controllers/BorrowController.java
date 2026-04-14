package org.example.session8.controllers;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.session8.dto.request.BorrowCreateDTO;
import org.example.session8.entities.Borrow;
import org.example.session8.repositories.BorrowRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.example.session8.services.BorrowService;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/borrows")
public class BorrowController {
    private final BorrowRepository borrowRepository;
    private final BorrowService borrowService;

    @PostMapping
    public ResponseEntity<?> createBorrow(@Valid @RequestBody BorrowCreateDTO dto) {
        Borrow borrow = new Borrow();
        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());

        return ResponseEntity.status(HttpStatus.CREATED).body(borrowRepository.save(borrow));
    }

    @PatchMapping("/{id}/return")
    public ResponseEntity<?> returnBook(@PathVariable Long id) {
        Borrow borrow = borrowService.returnBook(id);
        return ResponseEntity.ok(borrow);
    }
}
