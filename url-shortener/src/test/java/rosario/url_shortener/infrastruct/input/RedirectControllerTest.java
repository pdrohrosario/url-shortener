package rosario.url_shortener.infrastruct.input;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import rosario.url_shortener.application.ports.input.useCases.GetCompleteAddressFromUrlMapping;
import rosario.url_shortener.infrastruct.adapter.input.RedirectController;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.restdocs.mockmvc.RestDocumentationRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RedirectController.class)
public class RedirectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GetCompleteAddressFromUrlMapping getCompleteAdressFromUrlMapping;

    @Test
    void shoudRedirectWhenShorteCodeGiven() throws Exception{
        String shortCode = "abc123";
        String completeUrl = "https://www.terra.com.br/";
        when(getCompleteAdressFromUrlMapping.execute(anyString())).thenReturn(completeUrl);

        mockMvc.perform(get("/" + shortCode))
                .andExpect(status().isSeeOther())
                .andExpect(header().string("Location", completeUrl));
    }

    @Test
    void shouldNotRedirectWhenShorteCodeIsBlank() throws Exception{
        String shortCode = " ";
        String completeUrl = "https://www.terra.com.br/";
        when(getCompleteAdressFromUrlMapping.execute(anyString())).thenReturn(completeUrl);

        mockMvc.perform(get("/" + shortCode))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

}
