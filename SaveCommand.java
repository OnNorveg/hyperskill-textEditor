package editor;

import javax.swing.*;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class SaveCommand extends Command{

    public SaveCommand(TextEditor editor){
        super(editor);
    }

    @Override
    public void execute() {
        editor.fileChooser.setVisible(true);
        int returnValue = editor.fileChooser.showSaveDialog(null);
        if(returnValue == JFileChooser.APPROVE_OPTION){
            try (OutputStream stream = new FileOutputStream(editor.fileChooser.getSelectedFile())) {
                stream.write(editor.textArea.getText().getBytes());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(editor, "Cannot save file",
                        "ERROR", JOptionPane.WARNING_MESSAGE);
            }
        }
        editor.fileChooser.setVisible(false);
    }
}
