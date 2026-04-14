package org.example.session8.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.session8.dto.request.ReaderCreateDTO;
import org.example.session8.services.ReaderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/readers")
@RequiredArgsConstructor
public class ReaderController {

    private final ReaderService readerService;

    @PostMapping
    public ResponseEntity<?> createReader(@Valid @ModelAttribute ReaderCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(readerService.createReader(dto));
    }
}
