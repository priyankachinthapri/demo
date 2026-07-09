package com.library.demo.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BookTest {

	@Test
	void constructorSetsCoreFields() {
		Book book = new Book(1, "Clean Code", "Robert Martin", "978-0132350884");

		assertEquals(1, book.getId());
		assertEquals("Clean Code", book.getbName());
		assertEquals("Robert Martin", book.getAuthor());
		assertEquals("978-0132350884", book.getIsbn());
	}

	@Test
	void gettersReturnValuesSetBySetters() {
		Book book = new Book();
		book.setId(10);
		book.setbName("Effective Java");
		book.setAuthor("Joshua Bloch");
		book.setIsbn("978-0134685991");
		book.setSid(5);
		book.setSname("Alice");

		assertEquals(10, book.getId());
		assertEquals("Effective Java", book.getbName());
		assertEquals("Joshua Bloch", book.getAuthor());
		assertEquals("978-0134685991", book.getIsbn());
		assertEquals(5, book.getSid());
		assertEquals("Alice", book.getSname());
	}
}
