package editor;

import javax.swing.*;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class LoadCommand extends Command {

    public LoadCommand(TextEditor editor){
        super(editor);
    }

    @Override
    public void execute() {
        try(InputStream stream = Files.newInputStream(Paths.get(editor.jTextField.getText()))){
            editor.textArea.setText(new String(stream.readAllBytes(), StandardCharsets.UTF_8));
        } catch (IOException e) {
            editor.textArea.setText("");
            JOptionPane.showMessageDialog(editor, "Cannot load file",
                    "ERROR", JOptionPane.WARNING_MESSAGE);
        }
    }
}
