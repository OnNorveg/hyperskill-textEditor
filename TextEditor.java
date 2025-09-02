package editor;

import javax.swing.*;
import java.awt.*;

public class TextEditor extends JFrame {

    JTextField jTextField;
    JButton saveButton;
    JButton loadButton;
    JTextArea textArea;
    JMenu jMenu;


    public TextEditor() {
        super("Text Editor");
        addMenu();
        addFilenameField();
        addSaveButton();
        addLoadButton();
        addScrollPane();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(435, 310);
        setLayout(new FlowLayout(FlowLayout.LEFT));
        setVisible(true);
    }

    private void addScrollPane(){
        textArea = new JTextArea(13, 37);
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
        saveButton.setPreferredSize(new Dimension(95, 20));
        saveButton.addActionListener(actionEvent ->
                executeCommand(new SaveCommand(this)));
        add(saveButton);
    }

    private void addLoadButton(){
        loadButton = new JButton("Load");
        loadButton.setName("LoadButton");
        loadButton.setPreferredSize(new Dimension(95, 20));
        loadButton.addActionListener(actionEvent ->
            executeCommand(new LoadCommand(this)));
        add(loadButton);
    }

    private void addMenu(){
        JMenuBar jMenuBar = new JMenuBar();
        jMenuBar.setPreferredSize(new Dimension(450,20));
        jMenu = new JMenu("File");
        jMenu.setName("MenuFile");
        JMenuItem menuLoad = new JMenuItem("Load");
        JMenuItem menuSave = new JMenuItem("Save");
        JMenuItem menuExit = new JMenuItem("Exit");
        menuLoad.setName("MenuLoad");
        menuSave.setName("MenuSave");
        menuExit.setName("MenuExit");
        jMenu.add(menuLoad);
        jMenu.add(menuSave);
        jMenu.addSeparator();
        jMenu.add(menuExit);
        jMenuBar.add(jMenu);
        menuLoad.addActionListener(actionEvent ->
                executeCommand(new LoadCommand(this)));
        menuSave.addActionListener(actionEvent ->
                executeCommand(new SaveCommand(this)));
        menuExit.addActionListener(actionEvent ->
                dispose());
        add(jMenuBar);
    }

    private void executeCommand(Command command) {
        command.execute();
    }
}
