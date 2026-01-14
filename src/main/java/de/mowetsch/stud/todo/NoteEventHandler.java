package de.mowetsch.stud.todo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


public class NoteEventHandler implements Runnable{


    private boolean isRunning = true;
    private final NoteHandler noteHandler;

    private List<Note> activeNotes = new ArrayList<>();



    public NoteEventHandler(NoteHandler noteHandler) { this.noteHandler = noteHandler;}




    public void run () {
        while(isRunning){

            checkNotes();


            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {e.printStackTrace();}
        }
    }


    private void checkNotes() {

        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        noteHandler.getAllNotes().forEach(note -> {if(note.getEndDate().equals(today) && note.getEndTime().equals(now))  activeNotes.add(note); });
    }

    public void stop() { isRunning = false;}
    public List<Note> getActiveNotes(){return this.activeNotes;}

}
