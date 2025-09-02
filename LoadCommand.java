package editor;

import javax.swing.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class LoadCommand extends Command {

    public LoadCommand(TextEditor editor){
        super(editor);
    }

    @Override
    public void execute() {
        editor.fileChooser.setVisible(true);
        int returnValue = editor.fileChooser.showOpenDialog(null);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            try (InputStream stream = new FileInputStream(editor.fileChooser.getSelectedFile())) {
                editor.textArea.setText(new String(stream.readAllBytes(), StandardCharsets.UTF_8));
            } catch (IOException e) {
                editor.textArea.setText("");
                JOptionPane.showMessageDialog(editor, "Cannot load file",
                        "ERROR", JOptionPane.WARNING_MESSAGE);
            }
        }
        editor.fileChooser.setVisible(false);
    }
}
