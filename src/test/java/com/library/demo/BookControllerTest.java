package com.library.demo;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.library.demo.controller.BookController;
import com.library.demo.model.Book;

@WebMvcTest(BookController.class)
class DemoApplicationTests2 extends AbstractControllerTest {

	@Test
	public void testaddStudent() throws Exception {
		mockMvc.perform( MockMvcRequestBuilders
				.post("/addBook")
			      .content(asJsonString(new Book(1, "test", "test", "test")))
			      .contentType(MediaType.APPLICATION_JSON)
			      .accept(MediaType.APPLICATION_JSON))
			      .andExpect(status().is(200));
	}

}
