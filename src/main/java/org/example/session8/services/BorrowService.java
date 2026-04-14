package org.example.session8.services;

import lombok.RequiredArgsConstructor;
import org.example.session8.entities.Book;
import org.example.session8.entities.Borrow;
import org.example.session8.entities.BorrowStatus;
import org.example.session8.exception.BookAlreadyReturnedException;
import org.example.session8.exception.ResourceNotFoundException;
import org.example.session8.repositories.BookRepository;
import org.example.session8.repositories.BorrowRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class BorrowService {

    private final BorrowRepository borrowRepository;
    private final BookRepository bookRepository;

    @Transactional
    public Borrow returnBook(Long ticketId) {
        Borrow borrow = borrowRepository.findById(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phiếu mượn có id = " + ticketId));

        if (BorrowStatus.RETURNED.equals(borrow.getStatus())) {
            throw new BookAlreadyReturnedException("Sách này đã được trả rồi");
        }

        borrow.setStatus(BorrowStatus.RETURNED);
        borrow.setReturnDate(LocalDate.now());

        Book book = bookRepository.findById(borrow.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sách với id = " + borrow.getBookId()));
        
        book.setStock(book.getStock() + 1);

        bookRepository.save(book);
        return borrowRepository.save(borrow);
    }
}
