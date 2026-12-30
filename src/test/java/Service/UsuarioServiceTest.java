package Service;

import br.com.consulplus.consulplus.ConsulplusApplication;
import br.com.consulplus.consulplus.model.Consulta;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = ConsulplusApplication.class)
@AutoConfigureMockMvc
public class UsuarioServiceTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveCadastrarUsuarioSemRetornarSenha() throws Exception {
        String cadastroUsuarioJson = """
                   {
                    "usuario": "pedro.teste",
                    "senha": "senhaSuperSecreta123",
                    "cpf": "52998224725",
                    "email": "usuarioteste@email.com"
                }
                """;

        mockMvc.perform(post("/cadastrarUsuario")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(cadastroUsuarioJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.cpf").value("52998224725"))
                .andExpect(jsonPath("$.senha").doesNotExist());

    }
}
