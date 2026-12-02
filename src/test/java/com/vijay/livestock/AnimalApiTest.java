package com.vijay.livestock;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/** End-to-end tests: real HTTP-style requests against the whole app. */
@SpringBootTest
@AutoConfigureMockMvc
class AnimalApiTest {

    @Autowired
    MockMvc mvc;

    private static final String COW = """
            {"tagId":"%s","species":"cow","breed":"Gir","ownerName":"Ravi"}""";

    @Test
    void createsAndFetchesAnAnimal() throws Exception {
        mvc.perform(post("/api/animals").contentType(MediaType.APPLICATION_JSON).content(COW.formatted("T-100")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.tagId").value("T-100"));

        mvc.perform(get("/api/animals/tag/T-100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ownerName").value("Ravi"));
    }

    @Test
    void rejectsDuplicateTag() throws Exception {
        mvc.perform(post("/api/animals").contentType(MediaType.APPLICATION_JSON).content(COW.formatted("T-200")))
                .andExpect(status().isCreated());
        mvc.perform(post("/api/animals").contentType(MediaType.APPLICATION_JSON).content(COW.formatted("T-200")))
                .andExpect(status().isConflict());
    }

    @Test
    void rejectsMissingFields() throws Exception {
        mvc.perform(post("/api/animals").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void returns404ForUnknownTag() throws Exception {
        mvc.perform(get("/api/animals/tag/NOPE")).andExpect(status().isNotFound());
    }

    @Test
    void addsAndListsHealthRecords() throws Exception {
        String body = mvc.perform(post("/api/animals").contentType(MediaType.APPLICATION_JSON).content(COW.formatted("T-300")))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        // Read the new animal's id from the JSON response.
        Integer id = JsonPath.read(body, "$.id");

        mvc.perform(post("/api/animals/" + id + "/health-records")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"type\":\"vaccination\",\"notes\":\"FMD booster\"}"))
                .andExpect(status().isCreated());

        mvc.perform(get("/api/animals/" + id + "/health-records"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].type").value("vaccination"));
    }
}
