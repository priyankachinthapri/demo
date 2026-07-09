package com.library.demo.service.impl;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.library.demo.model.Borrow;
import com.library.demo.repository.BorrowRepository;

@ExtendWith(MockitoExtension.class)
class BorrowServiceImplTest {

	@Mock
	private BorrowRepository borrowRepository;

	@InjectMocks
	private BorrowServiceImpl borrowService;

	@Test
	void updateBorrowListCallsRepositorySave() {
		Borrow borrow = new Borrow();
		borrow.setBid(1);
		borrow.setSid(2);

		borrowService.updateBorrowList(borrow);

		verify(borrowRepository).save(borrow);
	}

	@Test
	void getBorrowListReturnsRepositoryResult() {
		Borrow borrow = new Borrow();
		borrow.setSid(3);
		List<Borrow> borrows = Arrays.asList(borrow);
		when(borrowRepository.getbyStudentId(3)).thenReturn(borrows);

		List<Borrow> result = borrowService.getBorrowList(3);

		assertSame(borrows, result);
		verify(borrowRepository).getbyStudentId(3);
	}
}
