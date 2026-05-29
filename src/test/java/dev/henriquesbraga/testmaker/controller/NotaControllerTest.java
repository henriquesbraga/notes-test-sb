package dev.henriquesbraga.testmaker.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import dev.henriquesbraga.testmaker.service.NotaService;
import dev.henriquesbraga.testmaker.controller.NotaController;
import dev.henriquesbraga.testmaker.model.Nota;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
  import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(NotaController.class)
public class NotaControllerTest {

  
  @Autowired 
  private MockMvc mockMvc;

  @MockitoBean
  private NotaService notaService;


  @Test
  void shouldListAllNotes() throws Exception {
    Nota nota = new Nota();
    nota.setId(1L);
    nota.setTitulo("Nota 1");
    nota.setConteudo("Conteudo da nota");


    when(notaService.listarTodas()).thenReturn(List.of(nota));

    mockMvc.perform(get("/api/notas"))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$[0].id").value(1))
      .andExpect(jsonPath("$[0].titulo").value("Nota 1"))
      .andExpect(jsonPath("$[0].conteudo").value("Conteudo da nota"));
  }


  @Test
  void shouldCreateAnNote() throws  Exception {
    Nota notaCriada = new Nota();
    notaCriada.setId(1L);
    notaCriada.setTitulo("Minha nota");
    notaCriada.setConteudo("Conteudo da nota");

    when(notaService.criar(any(Nota.class))).thenReturn(notaCriada);

    mockMvc.perform(post("/api/notas")
      .contentType(MediaType.APPLICATION_JSON)
      .content("""
                {
                  "titulo": "Minha nota",
                  "conteudo": "Conteudo da nota"
                }
            """))
      .andExpect(status().isCreated())
      .andExpect(jsonPath("$.id").value(1))
      .andExpect(jsonPath("$.titulo").value("Minha nota"))
      .andExpect(jsonPath("$.conteudo").value("Conteudo da nota"));
  }



  @Test
  void shouldUpdateAnNote() throws Exception {

    Nota notaAtualizada = new Nota();
    notaAtualizada.setId(1L);
    notaAtualizada.setTitulo("Titulo atualizado");
    notaAtualizada.setConteudo("Conteudo atualizado");

    when(notaService.atualizar(eq(1L), any(Nota.class)))
      .thenReturn(Optional.of(notaAtualizada));

    mockMvc.perform(put("/api/notas/1")
      .contentType(MediaType.APPLICATION_JSON)
      .content("""
            {
              "titulo": "Titulo atualizado",
              "conteudo": "Conteudo atualizado"
            }
        """))
    .andExpect(status().isOk())
    .andExpect(jsonPath("$.id").value(1))
    .andExpect(jsonPath("$.titulo").value("Titulo atualizado"))
    .andExpect(jsonPath("$.conteudo").value("Conteudo atualizado"));
  }

  @Test
  void shouldReturnNotFoundWhenUpdateAInexistentNote() throws Exception {
    when(notaService.atualizar(eq(99L), any(Nota.class)))
      .thenReturn(Optional.empty());

    mockMvc.perform(put("/api/notas/99")
      .contentType(MediaType.APPLICATION_JSON)
      .content("""
            {
              "titulo": "Titulo atualizado",
              "conteudo": "Conteudo atualizado"
            }
        """))
    .andExpect(status().isNotFound());
  }

  @Test
  void deveDeletarUmaNota() throws Exception {

    // Quando o controller chamar notaService.deletar(1L), finja que a nota existia e que foi deletada com sucesso.
    when(notaService.deletar(1L)).thenReturn(true);
    mockMvc.perform(delete("/api/notas/1"))
      .andExpect(status().isNoContent());
  }


}
