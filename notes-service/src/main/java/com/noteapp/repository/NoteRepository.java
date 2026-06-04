package com.noteapp.repository;

import com.noteapp.model.Note;

import java.util.List;
import java.util.Optional;

public interface NoteRepository {

    Note save(Note note);

    Optional<Note> findById(Long id);

    List<Note> findAll();

    List<Note> findByTag(String tag);

    Note update(Note note);

    void deleteById(Long id);

    boolean existsById(Long id);
}
