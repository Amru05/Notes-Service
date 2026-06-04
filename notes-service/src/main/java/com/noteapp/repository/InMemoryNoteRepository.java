package com.noteapp.repository;

import com.noteapp.model.Note;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryNoteRepository implements NoteRepository {

    private final Map<Long, Note> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Note save(Note note) {
        note.setId(idGenerator.getAndIncrement());
        store.put(note.getId(), note);
        return note;
    }

    @Override
    public Optional<Note> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Note> findAll() {
        return List.copyOf(store.values());
    }

    @Override
    public List<Note> findByTag(String tag) {
        return store.values().stream()
                .filter(note -> note.getTags() != null && note.getTags().contains(tag))
                .collect(Collectors.toList());
    }

    @Override
    public Note update(Note note) {
        store.put(note.getId(), note);
        return note;
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return store.containsKey(id);
    }
}
