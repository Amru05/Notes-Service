package com.noteapp.service;

import com.noteapp.exception.NoteNotFoundException;
import com.noteapp.model.Note;
import com.noteapp.repository.NoteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NoteServiceImplTest {

    @Mock
    private NoteRepository noteRepository;

    private NoteService noteService;

    @BeforeEach
    void setUp() {
        noteService = new NoteServiceImpl(noteRepository);
    }

    @Test
    void createNote_shouldSaveAndReturnNote() {
        Note input = new Note("Title", "Content", List.of("work"));
        when(noteRepository.save(any(Note.class))).thenAnswer(invocation -> {
            Note saved = invocation.getArgument(0);
            saved.setId(1L);
            return saved;
        });

        Note result = noteService.createNote(input);

        assertNotNull(result.getId());
        assertEquals("Title", result.getTitle());
        assertEquals("Content", result.getContent());
        assertNotNull(result.getCreatedAt());
        verify(noteRepository).save(any(Note.class));
    }

    @Test
    void createNote_withBlankTitle_shouldThrowException() {
        Note input = new Note("", "Content", List.of());

        assertThrows(IllegalArgumentException.class, () -> noteService.createNote(input));
        verify(noteRepository, never()).save(any());
    }

    @Test
    void getNoteById_existingId_shouldReturnNote() {
        Note note = new Note("Title", "Content", List.of());
        note.setId(1L);
        when(noteRepository.findById(1L)).thenReturn(Optional.of(note));

        Note result = noteService.getNoteById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Title", result.getTitle());
    }

    @Test
    void getNoteById_nonExistingId_shouldThrowNotFound() {
        when(noteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoteNotFoundException.class, () -> noteService.getNoteById(99L));
    }

    @Test
    void getAllNotes_withoutTag_shouldReturnAll() {
        when(noteRepository.findAll()).thenReturn(List.of(new Note(), new Note()));

        List<Note> result = noteService.getAllNotes(null);

        assertEquals(2, result.size());
        verify(noteRepository).findAll();
        verify(noteRepository, never()).findByTag(any());
    }

    @Test
    void getAllNotes_withTag_shouldFilterByTag() {
        when(noteRepository.findByTag("work")).thenReturn(List.of(new Note()));

        List<Note> result = noteService.getAllNotes("work");

        assertEquals(1, result.size());
        verify(noteRepository).findByTag("work");
        verify(noteRepository, never()).findAll();
    }

    @Test
    void updateNote_existingId_shouldUpdateAndReturn() {
        Note existing = new Note("Old", "Old content", List.of());
        existing.setId(1L);
        Note update = new Note("New", "New content", List.of("work"));

        when(noteRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(noteRepository.update(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Note result = noteService.updateNote(1L, update);

        assertEquals("New", result.getTitle());
        assertEquals("New content", result.getContent());
        assertEquals(List.of("work"), result.getTags());
    }

    @Test
    void deleteNote_existingId_shouldDelete() {
        when(noteRepository.existsById(1L)).thenReturn(true);

        noteService.deleteNote(1L);

        verify(noteRepository).deleteById(1L);
    }

    @Test
    void deleteNote_nonExistingId_shouldThrowNotFound() {
        when(noteRepository.existsById(99L)).thenReturn(false);

        assertThrows(NoteNotFoundException.class, () -> noteService.deleteNote(99L));
        verify(noteRepository, never()).deleteById(any());
    }
}
