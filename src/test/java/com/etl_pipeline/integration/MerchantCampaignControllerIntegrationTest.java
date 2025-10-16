package com.etl_pipeline.integration;

import com.etl_pipeline.dto.MerchantCampaignDto;
import com.etl_pipeline.service.MerchantCampaignService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1",
        "spring.datasource.driverClassName=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=none",
        "spring.sql.init.mode=always"
})
class MerchantCampaignControllerIntegrationTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private ObjectMapper objectMapper;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void shouldReturnAllCampaigns() throws Exception {
        mockMvc.perform(get("/api/merchant-campaigns"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("MyBag Autumn Collection"));
    }

    @Test
    void shouldReturnCampaignById() throws Exception {
        mockMvc.perform(get("/api/merchant-campaigns/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("MyBag Autumn Collection"));
    }

    @Test
    void shouldSaveNewCampaign() throws Exception {
        MerchantCampaignDto dto = new MerchantCampaignDto(
                null,
                "JUnit 5 Integration Campaign",
                "CPA",
                BigDecimal.valueOf(100),
                LocalDate.now(),
                LocalDate.now().plusDays(30),
                "active",
                1,
                "MyBag"
        );

        mockMvc.perform(post("/api/merchant-campaigns")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("JUnit 5 Integration Campaign"));
    }

    @Test
    void shouldDeleteCampaign() throws Exception {
        mockMvc.perform(delete("/api/merchant-campaigns/1"))
                .andExpect(status().isNoContent());
    }

    // Test the global exception handler
    @Test
    void shouldReturnConflictOnDataIntegrityViolation() throws Exception {
        var service = context.getBean(MerchantCampaignService.class);
        MerchantCampaignService spyService = org.mockito.Mockito.spy(service);
        org.mockito.Mockito.doThrow(new DataIntegrityViolationException("FK constraint failed"))
                .when(spyService).deleteById(999);

        MockMvc mockMvcWithSpy = MockMvcBuilders.standaloneSetup(
                        new com.etl_pipeline.rest.MerchantCampaignController(spyService))
                .setControllerAdvice(new com.etl_pipeline.Exception.GlobalExceptionHandler())
                .build();

        mockMvcWithSpy.perform(delete("/api/merchant-campaigns/999"))
                .andExpect(status().isConflict())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Database violation")));
    }
}
