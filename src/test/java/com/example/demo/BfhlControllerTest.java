package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class BfhlControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testBfhlEndpoint() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("a", "1", "334", "4", "R", "$"));

        ResponseEntity<BfhlResponse> response = restTemplate.postForEntity("/bfhl", request, BfhlResponse.class);

        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isIs_success());
        assertEquals("priyanshu_sharma_10122005", response.getBody().getUser_id());
    }
}
