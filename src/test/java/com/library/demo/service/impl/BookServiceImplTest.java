package com.library.demo.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.library.demo.model.Book;
import com.library.demo.repository.BookRepository;

@ExtendWith(MockitoExtension.class)
class BookServiceImplTest {

	@Mock
	private BookRepository bookRepository;

	@InjectMocks
	private BookServiceImpl bookService;

	@Test
	void getBooksReturnsRepositoryResult() {
		List<Book> books = Arrays.asList(new Book(1, "a", "auth", "isbn"), new Book(2, "b", "auth2", "isbn2"));
		when(bookRepository.findAll()).thenReturn(books);

		List<Book> result = bookService.getBooks();

		assertSame(books, result);
		verify(bookRepository).findAll();
	}

	@Test
	void addBookDelegatesToRepositorySave() {
		Book book = new Book(1, "a", "auth", "isbn");
		when(bookRepository.save(book)).thenReturn(book);

		Book result = bookService.addBook(book);

		assertSame(book, result);
		verify(bookRepository).save(book);
	}

	@Test
	void getBookByIdReturnsRepositoryResult() {
		Book book = new Book(5, "a", "auth", "isbn");
		when(bookRepository.findById(5)).thenReturn(Optional.of(book));

		Optional<Book> result = bookService.getBookById(5);

		assertTrue(result.isPresent());
		assertEquals(book, result.get());
		verify(bookRepository).findById(5);
	}

	@Test
	void getBookByIdReturnsEmptyWhenMissing() {
		when(bookRepository.findById(99)).thenReturn(Optional.empty());

		Optional<Book> result = bookService.getBookById(99);

		assertTrue(result.isEmpty());
	}

	@Test
	void updateBookCallsRepositorySave() {
		Book book = new Book(1, "a", "auth", "isbn");

		bookService.updateBook(book);

		verify(bookRepository).save(book);
	}

	@Test
	void deleteBookCallsRepositoryDeleteById() {
		bookService.deleteBook(7);

		verify(bookRepository).deleteById(7);
	}
}
