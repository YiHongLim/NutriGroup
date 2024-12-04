package myapp;

import myapp.Controller.StringController;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@WebMvcTest(StringController.class)
public class MikhailSystemTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testComplexDataSubmission() throws Exception {

        mockMvc.perform(MockMvcRequestBuilders.post("/submit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"key\": \"value\"}"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.response").value("expectedValue"));
    }

    @Test
    public void testPageRenderingAndContent() throws Exception {
        
        mockMvc.perform(MockMvcRequestBuilders.get("/page"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().string(org.hamcrest.Matchers.containsString("Expected Page Content")));
    }

    @Test
    public void testDatabaseInteraction() throws Exception {

        mockMvc.perform(MockMvcRequestBuilders.get("/data"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.dataList[0].name").value("John"));
    }

    @Test
    public void testAuthorizationAndAccessControl() throws Exception {

        mockMvc.perform(MockMvcRequestBuilders.get("/protected-resource")
                        .header("Authorization", "Bearer sampleToken"))
                .andExpect(MockMvcResultMatchers.status().isForbidden());
    }
}
