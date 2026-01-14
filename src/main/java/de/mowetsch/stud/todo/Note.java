package de.mowetsch.stud.todo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Note {

    private boolean isDone;
    private Priority priority;
    private  final String name;
    private final String message;
    private LocalDate endDate;
    private LocalTime endTime;





    public Note(String name, String message, Priority priority,LocalTime endTime , LocalDate endDate) {

        this.name = name;
        this.message = message;
        this.priority = priority;
        this.endDate = endDate;
        this.endTime = endTime;
    }


    public Priority getPriority() {return this.priority;}
    public LocalDate getEndDate() {return this.endDate;}
    public LocalTime getEndTime() {return this.endTime;}
    public boolean getIsDone() {return this.isDone;}
    public String getMessage() {return this.message;}
    public String getName() {return this.name;}

    public void setDone(){ this.isDone = true;}
    public void setPriority(Priority priority) {
        this.priority = priority;
    }
    public void setEnd(LocalDate endDate, LocalTime endTime) {this.endDate = endDate;this.endTime = endTime;}

    public String getFormatedInfo(){
        String formatedInfo = "";
        DateTimeFormatter dateformatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        formatedInfo = this.endDate.format(dateformatter) + ", " + this.endTime.format(timeFormatter) + "  " + this.priority;
        return formatedInfo;
    }
}

