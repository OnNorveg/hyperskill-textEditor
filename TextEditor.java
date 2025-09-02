package editor;

import javax.swing.*;
import java.awt.*;

public class TextEditor extends JFrame {

    JTextField jTextField;
    JButton saveButton;
    JButton loadButton;
    JTextArea textArea;


    public TextEditor() {
        super("Text Editor");
        addFilenameField();
        addSaveButton();
        addLoadButton();
        addScrollPane();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 300);
        setLayout(new FlowLayout(FlowLayout.LEFT));
        setVisible(true);
    }

    private void addScrollPane(){
        textArea = new JTextArea(13, 38);
        textArea.setName("TextArea");
        JScrollPane jScrollPane = new JScrollPane(textArea);
        jScrollPane.setName("ScrollPane");
        setLocation(500,200);
        add(jScrollPane);
    }

    private void addFilenameField(){
        jTextField = new JTextField(18);
        jTextField.setName("FilenameField");
        add(jTextField);
    }

    private void addSaveButton(){
        saveButton = new JButton("Save");
        saveButton.setName("SaveButton");
        saveButton.setPreferredSize(new Dimension(100, 20));
        saveButton.addActionListener(actionEvent ->
                executeCommand(new SaveCommand(this)));
        add(saveButton);
    }

    private void addLoadButton(){
        loadButton = new JButton("Load");
        loadButton.setName("LoadButton");
        loadButton.setPreferredSize(new Dimension(100, 20));
        loadButton.addActionListener(actionEvent ->
            executeCommand(new LoadCommand(this)));
        add(loadButton);
    }

    private void executeCommand(Command command) {
        command.execute();
    }
}
