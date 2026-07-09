package com.library.demo;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.library.demo.controller.StudentController;
import com.library.demo.model.Student;

@WebMvcTest(StudentController.class)
class DemoApplicationTests extends AbstractControllerTest {

	@Test
	public void testaddStudent() throws Exception {
		mockMvc.perform( MockMvcRequestBuilders
				.post("/addStudent")
			      .content(asJsonString(new Student(1, "test", 1, "test")))
			      .contentType(MediaType.APPLICATION_JSON)
			      .accept(MediaType.APPLICATION_JSON))
			      .andExpect(status().is(200));

	}

	@Test
	public void ViewStudents() throws Exception {
		mockMvc.perform( MockMvcRequestBuilders
				.get("/viewStudents")
			      .contentType(MediaType.APPLICATION_JSON)
			      .accept(MediaType.APPLICATION_JSON))
			      .andExpect(status().is(200));

	}

}
