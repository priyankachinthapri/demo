package com.library.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.library.demo.service.BookService;
import com.library.demo.service.BorrowService;
import com.library.demo.service.StudentService;

/**
 * Shared test support for {@code @WebMvcTest} controller tests: common mocked
 * collaborators, {@link MockMvc} setup, and JSON serialization helper.
 */
public abstract class AbstractControllerTest {

	@MockBean
	protected StudentService studentService;

	@MockBean
	protected BookService bookService;

	@MockBean
	protected BorrowService borrowService;

	@Autowired
	private WebApplicationContext context;

	protected MockMvc mockMvc;

	@org.junit.jupiter.api.BeforeEach
	public void setup() {
		this.mockMvc = MockMvcBuilders
			.webAppContextSetup(this.context)
			.build();
	}

	protected static String asJsonString(final Object obj) {
		try {
			return new ObjectMapper().writeValueAsString(obj);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}
