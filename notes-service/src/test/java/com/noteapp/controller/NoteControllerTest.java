package com.noteapp.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.noteapp.exception.NoteNotFoundException;
import com.noteapp.model.Note;
import com.noteapp.service.NoteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(NoteController.class)
class NoteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private NoteService noteService;

    @Test
    void createNote_shouldReturn201() throws Exception {
        Note input = new Note("Title", "Content", List.of("work"));
        Note output = new Note("Title", "Content", List.of("work"));
        output.setId(1L);
        output.setCreatedAt(LocalDateTime.now());

        when(noteService.createNote(any())).thenReturn(output);

        mockMvc.perform(post("/notes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Title"));
    }

    @Test
    void getNoteById_existingId_shouldReturn200() throws Exception {
        Note note = new Note("Title", "Content", List.of());
        note.setId(1L);
        when(noteService.getNoteById(1L)).thenReturn(note);

        mockMvc.perform(get("/notes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getNoteById_nonExistingId_shouldReturn404() throws Exception {
        when(noteService.getNoteById(99L)).thenThrow(new NoteNotFoundException(99L));

        mockMvc.perform(get("/notes/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void getAllNotes_withTag_shouldReturnFiltered() throws Exception {
        Note note = new Note("Title", "Content", List.of("work"));
        note.setId(1L);
        when(noteService.getAllNotes("work")).thenReturn(List.of(note));

        mockMvc.perform(get("/notes?tag=work"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1));
    }

    @Test
    void deleteNote_shouldReturn204() throws Exception {
        doNothing().when(noteService).deleteNote(1L);

        mockMvc.perform(delete("/notes/1"))
                .andExpect(status().isNoContent());
    }
}
