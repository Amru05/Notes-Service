package com.noteapp.service;

import com.noteapp.exception.NoteNotFoundException;
import com.noteapp.model.Note;
import com.noteapp.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;

    public NoteServiceImpl(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @Override
    public Note createNote(Note note) {
        if (note.getTitle() == null || note.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title must not be blank");
        }
        if (note.getContent() == null || note.getContent().isBlank()) {
            throw new IllegalArgumentException("Content must not be blank");
        }
        note.setCreatedAt(LocalDateTime.now());
        return noteRepository.save(note);
    }

    @Override
    public Note getNoteById(Long id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException(id));
    }

    @Override
    public List<Note> getAllNotes(String tag) {
        if (tag != null && !tag.isBlank()) {
            return noteRepository.findByTag(tag);
        }
        return noteRepository.findAll();
    }

    @Override
    public Note updateNote(Long id, Note note) {
        Note existing = noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException(id));

        if (note.getTitle() == null || note.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title must not be blank");
        }

        existing.setTitle(note.getTitle());
        existing.setContent(note.getContent());
        existing.setTags(note.getTags());

        return noteRepository.update(existing);
    }

    @Override
    public void deleteNote(Long id) {
        if (!noteRepository.existsById(id)) {
            throw new NoteNotFoundException(id);
        }
        noteRepository.deleteById(id);
    }
}
