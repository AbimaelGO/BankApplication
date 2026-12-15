package com.devsu.hackerearth.backend.client;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

import com.devsu.hackerearth.backend.client.model.Client;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;

import com.devsu.hackerearth.backend.client.controller.ClientController;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.service.ClientService;

@SpringBootTest
@AutoConfigureMockMvc
public class sampleTest {

    	@Autowired
	private MockMvc mockMvc;

	private ClientService clientService = mock(ClientService.class);
	private ClientController clientController = new ClientController(clientService);

    @Test
    void createClientTest() {
        // Arrange
        ClientDto newClient = new ClientDto(1L, "Dni", "Name", "Password", "Gender", 1, "Address", "9999999999", true);
        ClientDto createdClient = new ClientDto(1L, "Dni", "Name", "Password", "Gender", 1, "Address", "9999999999", true);
        when(clientService.create(newClient)).thenReturn(createdClient);

        // Act
        ResponseEntity<ClientDto> response = clientController.create(newClient);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(createdClient, response.getBody());
    }

    @Test
    void createClientEntityTest(){
        Client client = new Client();

        client.setName("Test abimael cliente");
        client.setDni("000000");
        client.setPassword("Testdevsu");
        client.setGender("M");
        client.setPhone("99999");
        client.setAddress("Mexico, Queretaro");
        client.setAge(27);

        assertEquals("Test abimael cliente", client.getName());
        assertEquals("000000", client.getDni());

    }
/*
    	@Test
		void createClientIntegrationTest() throws Exception{

			String clientJson = "{" +
			"\"dni\":\"99999\","
			+ "\"name\":\"Abimael Guerra\","
			+ "\"password\":\"devsu123\","
			+ "\"gender\":\"M\","
			+ "\"age\":27\","
			+ "\"address\":\"Mexico, Qro.\","
			+ "\"phone\":\"99992\","
			+ "\"isActive\":true\","
			+ "}";

			mockMvc.perform(post("/api/clients").contentType(MediaType.APPLICATION_JSON).content(clientJson)).andDo(print())
            .andExpect(status().isCreated())
			.andExpect(jsonPath("$.name").value("Abimael Guerra"));
		}*/
        @Test
		void createClientIntegrationTest() throws Exception{
            mockMvc.perform(get("/api/clients")).andDo(print()).andExpect(status().isOk());
        }

}
