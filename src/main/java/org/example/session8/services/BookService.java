package org.example.session8.services;

import lombok.RequiredArgsConstructor;
import org.example.session8.dto.request.BookCreateDTO;
import org.example.session8.dto.request.BookUpdateStockDTO;
import org.example.session8.entities.Book;
import org.example.session8.exception.ResourceNotFoundException;
import org.example.session8.repositories.BookRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final String UPLOAD_DIR = "src/main/resources/uploads/";

    public Book createBook(BookCreateDTO bookCreateDTO) throws IOException {
        if (bookCreateDTO.getCoverImage() == null || bookCreateDTO.getCoverImage().isEmpty()) {
            throw new IllegalArgumentException("Ảnh bìa không được để trống!");
        }

        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String fileName = UUID.randomUUID().toString() + "_" + bookCreateDTO.getCoverImage().getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);

        Files.copy(bookCreateDTO.getCoverImage().getInputStream(),
                filePath,
                StandardCopyOption.REPLACE_EXISTING);

        Book book = new Book();
        book.setTitle(bookCreateDTO.getTitle());
        book.setAuthor(bookCreateDTO.getAuthor());
        book.setStock(bookCreateDTO.getStock());
        book.setCoverUrl(UPLOAD_DIR + fileName);

        return bookRepository.save(book);
    }

    public Book updateBook(Long id, BookUpdateStockDTO bookUpdateStockDTO) {
        Book book = bookRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Không tìm thấy sách có id = " + id)
        );
        book.setStock(bookUpdateStockDTO.getStock());
        return bookRepository.save(book);
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cuốn sách có ID " + id + " không tồn tại trong hệ thống!"));
    }
}
