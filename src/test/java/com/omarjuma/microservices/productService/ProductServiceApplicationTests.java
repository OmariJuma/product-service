package com.omarjuma.microservices.productService;

import io.restassured.RestAssured;
import org.hamcrest.Matcher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.shaded.org.hamcrest.Matchers;

@Import(TestcontainersConfiguration.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProductServiceApplicationTests {
	// This is an integration test for the Product Service application
	@ServiceConnection
	static PostgreSQLContainer postgresContainer = new PostgreSQLContainer<>("postgres:latest")
			.withDatabaseName("productdb")
			.withUsername("root")
			.withPassword("pass1234");

	@LocalServerPort
	private Integer port;

	@BeforeEach
	void setUp(){
		RestAssured.baseURI = "http://localhost";
		RestAssured.port = port;
	}

	static{
		postgresContainer.start();
	}

	@Test
	void shouldCreateProduct() {
		String requestBody = """
				{
					"name": "Test Product",
					"description": "This is a test product",
					"price": 99.99
				}
				""";
		RestAssured.given().contentType("application/json")
				.body(requestBody)
				.when()
				.post("/api/v1/products")
				.then()
				.statusCode(201)
				.body("id", (Matcher<?>) Matchers.notNullValue())
				.body("name",  (Matcher<?>) Matchers.equalTo("Test Product"))
				.body("description",  (Matcher<?>) Matchers.equalTo("This is a test product"))
				.body("price", (Matcher<?>) Matchers.equalTo(99.99f));
	}

}
