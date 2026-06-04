package com.noteapp.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class Note {

    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private List<String> tags;

    public Note() {
    }

    public Note(String title, String content, List<String> tags) {
        this.title = title;
        this.content = content;
        this.createdAt = LocalDateTime.now();
        this.tags = tags != null ? tags : List.of();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Note note = (Note) o;
        return Objects.equals(id, note.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
