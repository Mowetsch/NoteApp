package de.mowetsch.stud.todo;

import de.mowetsch.stud.database.JsonHandler;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class NoteHandler {

    private List<Note> notes = new ArrayList<Note>();
    private final JsonHandler jsonHandler;


    public NoteHandler(JsonHandler jsonHandler) {
        this.jsonHandler = jsonHandler;
        loadNotes();

    }


    public void addNote(String name, String message,Priority priority,LocalTime endTime,LocalDate endDate ) {
        Note note = new Note(name, message, priority, endTime, endDate);
        notes.add(note);
    }

    public void removeNote(String name) {
        notes.removeIf(note -> note.getName().equals(name));
    }

    public List<Note> getAllNotes() {
       return notes;
    }

    public List<String> getAllNoteNames() {
        List<String> formatedNotes = new ArrayList<>();
        for (Note note : notes) {
            formatedNotes.add(note.getName());
        }
        return formatedNotes;
    }
    public List<String> getAllNoteMessages() {
        List<String> formatedNotes = new ArrayList<>();
        for (Note note : notes) {
            formatedNotes.add(note.getName());
        }
        return formatedNotes;
    }
    public List<String> getAllNoteInfo() {
        List<String> formatedNotes = new ArrayList<>();
        for (Note note : notes) {
            formatedNotes.add(note.getFormatedInfo());
        }
        return formatedNotes;
    }

    public Note getNote(String name) {
        for (Note note : notes) {
            if (note.getName().equals(name)) {return note;}
        }
        return null;
    }


    private void loadNotes() {}
    public void storeNotes(List<Note> notes) {

    }
}
