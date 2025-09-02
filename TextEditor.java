package editor;

import javax.swing.*;
import java.awt.*;

public class TextEditor extends JFrame {

    JTextField jTextField;
    JButton saveButton;
    JButton openButton;
    JButton searchButton;
    JButton nextMatchButton;
    JButton previousMatchButton;
    JTextArea textArea;
    JMenu jMenu;
    JFileChooser fileChooser;
    JCheckBox useRegExCheckbox;


    public TextEditor() {
        super("Text Editor");
        addMenu();
        addOpenButton();
        addSaveButton();
        addFilenameField();
        addSearchButtons();
        addScrollPane();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 320);
        setLayout(new FlowLayout(FlowLayout.LEFT));
        setVisible(true);
    }

    private void addScrollPane(){
        textArea = new JTextArea(13, 43);
        textArea.setName("TextArea");
        JScrollPane jScrollPane = new JScrollPane(textArea);
        jScrollPane.setName("ScrollPane");
        setLocation(500,200);
        add(jScrollPane);
    }

    private void addFilenameField(){
        jTextField = new JTextField(18);
        jTextField.setPreferredSize(new Dimension(200,30));
        jTextField.setName("FilenameField");
        add(jTextField);
    }

    private void addSaveButton(){
        saveButton = new JButton(covertImage("Text Editor/task/src/editor/save.png"));
        saveButton.setName("SaveButton");
        saveButton.setPreferredSize(new Dimension(30, 30));
        saveButton.addActionListener(actionEvent ->
                executeCommand(new SaveCommand(this)));
        add(saveButton);
    }

    private void addOpenButton(){
        openButton = new JButton(covertImage("Text Editor/task/src/editor/arrow.png"));
        fileChooser = new JFileChooser("Text Editor\\task\\src\\editor\\");
        fileChooser.setName("FileChooser");
        fileChooser.setVisible(false);
        openButton.setName("OpenButton");
        openButton.setPreferredSize(new Dimension(30, 30));
        openButton.addActionListener(actionEvent ->
            executeCommand(new LoadCommand(this)));
        add(fileChooser);
        add(openButton);
    }

    private void addMenu(){
        JMenuBar jMenuBar = new JMenuBar();
        jMenuBar.setPreferredSize(new Dimension(500,20));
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

    private void addSearchButtons(){
        searchButton = new JButton(covertImage("Text Editor/task/src/editor/search.png"));
        searchButton.setName("StartSearchButton");
        searchButton.setPreferredSize(new Dimension(30, 30));
        SearchCommand searchCommand = new SearchCommand(this);
        searchButton.addActionListener(e -> executeCommand(searchCommand));
        add(searchButton);
        addPreviousMatchButton();
        addNextMatchButton();
        addUseRegExCheckbox(searchCommand);
    }

    private void addNextMatchButton(){
        nextMatchButton = new JButton(covertImage("Text Editor/task/src/editor/next.png"));
        nextMatchButton.setName("NextMatchButton");
        nextMatchButton.setPreferredSize(new Dimension(30, 30));
        add(nextMatchButton);
    }

    private void addPreviousMatchButton (){
        previousMatchButton = new JButton(covertImage("Text Editor/task/src/editor/previous.png"));
        previousMatchButton.setName("NextMatchButton");
        previousMatchButton.setPreferredSize(new Dimension(30, 30));
        add(previousMatchButton);
    }

    private void addUseRegExCheckbox(SearchCommand searchCommand){
        useRegExCheckbox = new JCheckBox("Use regex", false);
        useRegExCheckbox.setName("UseRegExCheckbox");
        useRegExCheckbox.addItemListener(searchCommand);
        add(useRegExCheckbox);
    }

    private void executeCommand(Command command) {
        command.execute();
    }

    private ImageIcon covertImage(String filePath){
        ImageIcon icon = new ImageIcon(filePath);
        Image scaledImage = icon.getImage().getScaledInstance(30, 30, Image.SCALE_DEFAULT);
        return new ImageIcon(scaledImage);
    }

    void selectText(int index, int length){
        textArea.setCaretPosition(index + length);
        textArea.select(index, index + length);
        textArea.grabFocus();
    }
}
