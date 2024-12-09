package myapp;

import myapp.Controller.StringController;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import myapp.Model.StringEntity;
import org.springframework.test.context.junit4.SpringRunner;

import static org.assertj.core.api.Assertions.assertThat;

@RunWith(SpringRunner.class)
@WebMvcTest(StringController.class)
public class MikhailSystemTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testReverseString() {
        String requestBody = "hello";
        ResponseEntity<StringEntity[]> response = restTemplate.postForEntity(
                "/reverse", requestBody, StringEntity[].class);

        assertThat(response.getBody()).isNotEmpty();
        assertThat(response.getBody()[0].getData()).isEqualTo("olleh");
    }

    @Test
    public void testCapitalizeString() {
        String requestBody = "hello";
        ResponseEntity<StringEntity[]> response = restTemplate.postForEntity(
                "/capitalize", requestBody, StringEntity[].class);

        assertThat(response.getBody()).isNotEmpty();
        assertThat(response.getBody()[0].getData()).isEqualTo("HELLO");
    }

    @Test
    public void testReverseStringMultipleEntries() {
        String requestBody1 = "apple";
        String requestBody2 = "banana";

        restTemplate.postForEntity("/reverse", requestBody1, StringEntity[].class);
        restTemplate.postForEntity("/reverse", requestBody2, StringEntity[].class);

        ResponseEntity<StringEntity[]> response = restTemplate.getForEntity("/reverse", StringEntity[].class);

        assertThat(response.getBody()).hasSizeGreaterThan(1);
    }

    @Test
    public void testCapitalizeStringDatabaseCheck() {
        String requestBody = "world";
        restTemplate.postForEntity("/capitalize", requestBody, StringEntity[].class);

        ResponseEntity<StringEntity[]> response = restTemplate.getForEntity("/capitalize", StringEntity[].class);

        assertThat(response.getBody()).isNotEmpty();
        assertThat(response.getBody()[0].getData()).isEqualTo("WORLD");
    }
}

