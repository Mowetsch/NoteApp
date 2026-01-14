package de.mowetsch.stud.form;

import de.mowetsch.stud.todo.NoteHandler;
import de.mowetsch.stud.todo.Priority;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.LocalTime;


public class todoForm {
    private  JPanel rootPanel;
    private JTable table_notes;
    private JButton button_add;
    private JButton button_remove;
    private JButton button_done;
    private JPanel JPanel_title;
    private JPanel JPanel_control;
    private JPanel JPanel_main;
    private JPanel JPanel_create;
    private JTextField textField_name;
    private JTextArea textArea_message;
    private JTextField textField_date;
    private JButton button_create;
    private JComboBox comboBox_date;
    private JPanel JPanel_create_control;
    private JScrollPane JScroll_main;
    private JTable JTable_main;


    private Boolean editorMode = false;
    private NoteHandler noteHandler;


    public todoForm(NoteHandler noteHandler) {

        this.noteHandler = noteHandler;
        createComboBox_date();
        loadTable_main();
        createButtons();

    }

    public  JPanel getRootPanel() { return this.rootPanel;}



    private void createComboBox_date() { comboBox_date.setModel(new DefaultComboBoxModel(Priority.values()));}


    private void loadTable_main() {
        Object[][] data = new Object[20][10];
        for (int i = 0; i < noteHandler.getAllNotes().toArray().length; i++) {


            data [i][0] = noteHandler.getAllNoteNames().get(i);
            data [i][1] = noteHandler.getAllNoteMessages().get(i);
            data [i][2] = noteHandler.getAllNoteInfo().get(i);

        }

        JTable_main.setModel(new DefaultTableModel(data , new String[] {"Name", "Message", "Info"} ));
    }



    private void createButtons() {
        button_create.addActionListener(e -> {System.out.println("button_create"); button_createAction();});
        button_remove.addActionListener(e -> {System.out.println("button_remove");  button_removeAction();});
    }




    private void button_createAction() {
        String name = textField_name.getText();
        String message = textArea_message.getText();
        String date = textField_date.getText();
        Priority priority = Priority.valueOf(comboBox_date.getSelectedItem().toString());

        noteHandler.addNote(name, message, priority, LocalTime.now(), LocalDate.now());
        loadTable_main();
    }

    private void button_removeAction() {

        noteHandler.removeNote(JTable_main.getModel().getValueAt(1, JTable_main.getSelectedColumn()).toString());
        loadTable_main();
    }



}
