package de.mowetsch.stud;

import de.mowetsch.stud.form.FormHandler;
import de.mowetsch.stud.database.JsonHandler;
import de.mowetsch.stud.todo.NoteEventHandler;
import de.mowetsch.stud.todo.NoteHandler;
import de.mowetsch.stud.todo.Priority;

import java.time.LocalDate;
import java.time.LocalTime;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    static JsonHandler jsonHandler;
    static NoteHandler noteHandler;
    static NoteEventHandler noteEventHandler;
    static FormHandler frameHandler;



    public static void main(String[] args) {

        RegisterHandlers();
        startListener();

        test();
       // for (int i = 0; i < 20000000 ; i++) {System.out.println(i);}

        noteHandler.addNote("reset", "das", Priority.HIGH, LocalTime.now(), LocalDate.now());


    }

    public static void RegisterHandlers(){

         jsonHandler = new JsonHandler();
         noteHandler = new NoteHandler(jsonHandler);
         noteEventHandler = new NoteEventHandler(noteHandler);
         frameHandler = new FormHandler(noteHandler, noteEventHandler);
    }

    public static void startListener(){

        Thread thread = new Thread(noteEventHandler);
        thread.start();
    }

    public static void test(){


        noteHandler.addNote("test", "das ist ein test", Priority.LOW, LocalTime.now(), LocalDate.now());
        noteHandler.addNote("neu", "das ist kein test", Priority.LOW, LocalTime.now(), LocalDate.now());
        System.out.println("test");
        System.out.println(noteHandler.getNote("neu").getName());
    }




}