package br.com.consulplus.consulplus.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:testes")
@AutoConfigureMockMvc
public class PacienteControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveRetornar201QuandoPacienteCriado() throws Exception {
        String paciente = """
                {
                   "nome": "Paciente Teste",
                   "dataNascimento": "14/09/1975",
                   "cpf": "66666666676"
                }
                """;
        mockMvc.perform(post("/paciente")
                .contentType(MediaType.APPLICATION_JSON)
                .content(paciente)).andExpect(status().isCreated());
    }
}
