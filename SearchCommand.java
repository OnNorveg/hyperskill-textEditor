package editor;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SearchCommand extends Command implements ItemListener {

    boolean useRegEx;

    SearchCommand(TextEditor editor) {
        super(editor);
        useRegEx = false;
    }

    @Override
    public void execute() {
        Runnable search = new Runnable() {
            @Override
            public void run() {
                String patternString = editor.jTextField.getText();
                if(useRegEx){
                    Pattern pattern = Pattern.compile(patternString);
                    Matcher matcher = pattern.matcher(editor.textArea.getText());
                }else{

                }
            }
        };
        SwingUtilities.invokeLater(search);
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        useRegEx = e.getStateChange() == ItemEvent.SELECTED;
    }
}
