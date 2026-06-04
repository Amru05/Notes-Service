package com.noteapp.service;

import com.noteapp.model.Note;

import java.util.List;

public interface NoteService {

    Note createNote(Note note);

    Note getNoteById(Long id);

    List<Note> getAllNotes(String tag);

    Note updateNote(Long id, Note note);

    void deleteNote(Long id);
}
