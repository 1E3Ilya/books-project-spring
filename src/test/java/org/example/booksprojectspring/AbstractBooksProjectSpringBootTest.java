package org.example.booksprojectspring;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.TestExecutionListeners;
import org.springframework.test.context.support.DependencyInjectionTestExecutionListener;
import org.testcontainers.containers.PostgreSQLContainer;

@SpringBootTest
@TestExecutionListeners(listeners = DependencyInjectionTestExecutionListener.class)
public class AbstractBooksProjectSpringBootTest {

    static final PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:14")
            .withUsername("test")
            .withPassword("test")
            .withDatabaseName("testdb");

    static {
        postgres.start();
    }

    @DynamicPropertySource
    static void overrideProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }
}
