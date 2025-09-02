package editor;

import javax.swing.*;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

public class SaveCommand extends Command{

    public SaveCommand(TextEditor editor){
        super(editor);
    }

    @Override
    public void execute() {
        try(OutputStream stream = Files.newOutputStream(Paths.get(editor.jTextField.getText()))){
            stream.write(editor.textArea.getText().getBytes());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(editor, "Cannot load file",
                    "ERROR", JOptionPane.WARNING_MESSAGE);
        }
    }
}
