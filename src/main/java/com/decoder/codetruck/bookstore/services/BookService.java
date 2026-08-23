package com.decoder.codetruck.bookstore.services;

import com.decoder.codetruck.bookstore.dtos.BookRecordDto;
import com.decoder.codetruck.bookstore.models.BookModel;
import com.decoder.codetruck.bookstore.repositories.BookRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final ReviewService reviewService;

    public BookService(BookRepository bookRepository, ReviewService reviewService) {
        this.bookRepository = bookRepository;
        this.reviewService = reviewService;
    }

    public List<BookModel> findAll() {
        return bookRepository.findAll();
    }

    public Optional<BookModel> findById(UUID id) {
        return bookRepository.findById(id);
    }

    // Creates a new book: copies the DTO fields into a new entity, asks the
    // ReviewService for the AI-generated review of the title (which may be null,
    // and null is allowed for this field) and persists the complete entity once.
    public BookModel save(BookRecordDto bookRecordDto) {
        var bookModel = new BookModel();
        BeanUtils.copyProperties(bookRecordDto, bookModel);
        bookModel.setReview(reviewService.generateReview(bookModel.getTitle()));
        return bookRepository.save(bookModel);
    }

    // Updates an existing book: copies the DTO fields over the entity already loaded
    // by the caller, keeping its id, and persists the result.
    public BookModel update(BookModel bookModel, BookRecordDto bookRecordDto) {
        BeanUtils.copyProperties(bookRecordDto, bookModel);
        return bookRepository.save(bookModel);
    }

    public void delete(BookModel bookModel) {
        bookRepository.delete(bookModel);
    }
}
