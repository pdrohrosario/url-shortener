package rosario.url_shortener.infrastruct.input;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.fasterxml.jackson.databind.ObjectMapper;

import rosario.url_shortener.application.ports.input.useCases.CreateUrlMapping;
import rosario.url_shortener.infrastruct.adapter.input.UrlMappingController;
import rosario.url_shortener.infrastruct.adapter.input.request.UrlMappingRequest;

@WebMvcTest(UrlMappingController.class)
public class UrlMappingControllerTest {
    
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreateUrlMapping createUrlMapping;

    @Test
    void shouldCreateUrlMappingAndReturn201() throws Exception {
        UrlMappingRequest request = new UrlMappingRequest("https://rieckpil.de/how-to-test-spring-boot-web-controller-the-right-way/");
        String url = "http://localhost:8080/www";
        String reqBody = new ObjectMapper().writeValueAsString(request);

        when(createUrlMapping.execute(anyString())).thenReturn(url);
        
        mockMvc.perform(
            MockMvcRequestBuilders.post("/create")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .accept(MediaType.APPLICATION_JSON_VALUE)
                .characterEncoding(StandardCharsets.UTF_8)
                .content(reqBody)
        ).andExpect(MockMvcResultMatchers.status().isCreated());   
    }

    @Test 
    void shouldReturnBadRequestWhenUrlIsNull() throws Exception{
        UrlMappingRequest request = new UrlMappingRequest(null);
        String reqBody = new ObjectMapper().writeValueAsString(request);
        
        mockMvc.perform(
            MockMvcRequestBuilders.post("/create")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .accept(MediaType.APPLICATION_JSON_VALUE)
                .characterEncoding(StandardCharsets.UTF_8)
                .content(reqBody)
        )
        .andExpect(MockMvcResultMatchers.status().isBadRequest())
        .andExpect(jsonPath("$.message").value("The url is a required field"));
    }

    @Test 
    void shouldReturnBadRequestWhenUrlIsMissingFromJson() throws Exception{
        
        mockMvc.perform(
            MockMvcRequestBuilders.post("/create")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .accept(MediaType.APPLICATION_JSON_VALUE)
                .characterEncoding(StandardCharsets.UTF_8)
                .content("{}")
        )
        .andExpect(MockMvcResultMatchers.status().isBadRequest())
        .andExpect(jsonPath("$.message").value("The url is a required field")); ; 
    }

    @Test 
    void shouldReturnBadRequestWhenUrlIsBlank() throws Exception{
        
        UrlMappingRequest request = new UrlMappingRequest("");
        String reqBody = new ObjectMapper().writeValueAsString(request);

        mockMvc.perform(
            MockMvcRequestBuilders.post("/create")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .accept(MediaType.APPLICATION_JSON_VALUE)
                .characterEncoding(StandardCharsets.UTF_8)
                .content(reqBody)
        )
        .andExpect(MockMvcResultMatchers.status().isBadRequest())
        .andExpect(jsonPath("$.message").value("The url is a required field")); ; 
    }

}