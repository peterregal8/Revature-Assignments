package com.cts;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
class StudentManagementApiApplicationTests {
	private static final String STUDENTS_URL = "/students";

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	@DisplayName("RULE-001 and RULE-007: name boundaries and rejected name requests preserve storage")
	void validatesNameRequiredAndLengthWithoutChangingStoredStudents() throws Exception {
		String minimumName = "Aaa";
		String maximumName = "A".repeat(30);

		mockMvc.perform(postStudent(studentJson(minimumName, "25", uniqueEmail())))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.name").value(minimumName));
		mockMvc.perform(postStudent(studentJson(maximumName, "25", uniqueEmail())))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.name").value(maximumName));

		assertRejectedCreateUnchanged(studentJson("Aa", "25", uniqueEmail()), 400);
		assertRejectedCreateUnchanged(studentJson("A".repeat(31), "25", uniqueEmail()), 400);
		assertRejectedCreateUnchanged("{\"age\":25,\"email\":\"" + uniqueEmail() + "\"}", 400);
		assertRejectedCreateUnchanged(studentJson("", "25", uniqueEmail()), 400);
	}

	@Test
	@DisplayName("RULE-002 and RULE-007: inclusive age limits and rejected adjacent ages preserve storage")
	void validatesAgeLimitsWithoutChangingStoredStudents() throws Exception {
		mockMvc.perform(postStudent(studentJson("Age Min", "18", uniqueEmail())))
				.andExpect(status().isCreated());
		mockMvc.perform(postStudent(studentJson("Age Max", "60", uniqueEmail())))
				.andExpect(status().isCreated());

		assertRejectedCreateUnchanged(studentJson("Age Low", "17", uniqueEmail()), 400);
		assertRejectedCreateUnchanged(studentJson("Age High", "61", uniqueEmail()), 400);
		assertRejectedCreateUnchanged(studentJson("Age Missing", "null", uniqueEmail()), 400);
	}

	@Test
	@DisplayName("RULE-003 and RULE-007: required valid email and rejected email requests preserve storage")
	void validatesEmailWithoutChangingStoredStudents() throws Exception {
		String validEmail = uniqueEmail();
		mockMvc.perform(postStudent(studentJson("Email Valid", "25", validEmail)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.email").value(validEmail));

		assertRejectedCreateUnchanged(studentJson("Email Invalid", "25", "not-an-email"), 400);
		assertRejectedCreateUnchanged(studentJson("Email Missing", "25", "null"), 400);
		assertRejectedCreateUnchanged("{\"name\":\"Email Missing\",\"age\":25}", 400);
	}

	@Test
	@DisplayName("RULE-004 and RULE-007: duplicate emails are case-insensitive conflicts and preserve storage")
	void rejectsDuplicateEmailsWithoutChangingStoredStudents() throws Exception {
		String email = uniqueEmail();
		mockMvc.perform(postStudent(studentJson("Original Student", "25", email)))
				.andExpect(status().isCreated());

		assertRejectedCreateUnchanged(studentJson("Exact Duplicate", "25", email), 409);
		assertRejectedCreateUnchanged(studentJson("Case Duplicate", "25", email.toUpperCase()), 409);
	}

	@Test
	@DisplayName("RULE-005: student IDs are automatically generated and unique")
	void generatesUniqueStudentIds() throws Exception {
		long firstId = createStudentAndReadId("First Student", uniqueEmail());
		long secondId = createStudentAndReadId("Second Student", uniqueEmail());

		assertNotEquals(firstId, secondId);
		mockMvc.perform(get(STUDENTS_URL + "/" + firstId)).andExpect(status().isOk());
		mockMvc.perform(get(STUDENTS_URL + "/" + secondId)).andExpect(status().isOk());
	}

	@Test
	@DisplayName("RULE-006 and RULE-007: missing student GET and DELETE return 404 without changing storage")
	void missingStudentRequestsReturnNotFoundWithoutChangingStorage() throws Exception {
		String beforeGet = getStudentList();
		mockMvc.perform(get(STUDENTS_URL + "/" + Long.MAX_VALUE))
				.andExpect(status().isNotFound());
		assertEquals(beforeGet, getStudentList(), "A missing-student GET must not change stored records");

		String beforeDelete = getStudentList();
		mockMvc.perform(delete(STUDENTS_URL + "/" + Long.MAX_VALUE))
				.andExpect(status().isNotFound());
		assertEquals(beforeDelete, getStudentList(), "A rejected DELETE must not change stored records");
	}

	@Test
	@DisplayName("RULE-005: successful create, retrieval, and deletion use the specified HTTP statuses")
	void returnsSpecifiedStatusesForSuccessfulOperations() throws Exception {
		long studentId = createStudentAndReadId("Status Student", uniqueEmail());
		mockMvc.perform(get(STUDENTS_URL)).andExpect(status().isOk());
		mockMvc.perform(get(STUDENTS_URL + "/" + studentId)).andExpect(status().isOk());
		mockMvc.perform(delete(STUDENTS_URL + "/" + studentId)).andExpect(status().isNoContent());
	}

	private void assertRejectedCreateUnchanged(String requestBody, int expectedStatus) throws Exception {
		String before = getStudentList();
		mockMvc.perform(postStudent(requestBody)).andExpect(status().is(expectedStatus));
		assertEquals(before, getStudentList(), "A rejected create request must not change stored records");
	}

	private String getStudentList() throws Exception {
		return mockMvc.perform(get(STUDENTS_URL))
				.andExpect(status().isOk())
				.andReturn()
				.getResponse()
				.getContentAsString();
	}

	private long createStudentAndReadId(String name, String email) throws Exception {
		MvcResult result = mockMvc.perform(postStudent(studentJson(name, "25", email)))
				.andExpect(status().isCreated())
				.andReturn();
		JsonNode response = objectMapper.readTree(result.getResponse().getContentAsString());
		assertTrue(response.hasNonNull("id"), "A created student must have a generated ID");
		assertTrue(response.get("id").isIntegralNumber(), "The generated ID must be an integer");
		return response.get("id").asLong();
	}

	private static org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder postStudent(String body) {
		return post(STUDENTS_URL).contentType(MediaType.APPLICATION_JSON).content(body);
	}

	private static String studentJson(String name, String age, String email) {
		return "{\"name\":\"" + name + "\",\"age\":" + age + ",\"email\":\"" + email + "\"}";
	}

	private static String uniqueEmail() {
		return "student-" + UUID.randomUUID() + "@example.com";
	}

}
