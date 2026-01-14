package de.mowetsch.stud.form;

import de.mowetsch.stud.todo.NoteEventHandler;
import de.mowetsch.stud.todo.NoteHandler;

import javax.swing.*;

public class FormHandler {

private final NoteHandler noteHandler;
private final NoteEventHandler noteEventHandler;

    public FormHandler(NoteHandler noteHandler, NoteEventHandler noteEventHandler) {
        this.noteHandler = noteHandler;
        this.noteEventHandler = noteEventHandler;

        SwingUtilities.invokeLater(new Runnable() { public void run() { create();}});
    }

    private void create() {

        todoForm form = new todoForm(noteHandler);
        JPanel root = form.getRootPanel();
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(root);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

}
