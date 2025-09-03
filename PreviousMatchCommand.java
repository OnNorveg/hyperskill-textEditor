package editor;

import java.util.Arrays;

public class PreviousMatchCommand extends Command{

    PreviousMatchCommand(TextEditor editor) {
        super(editor);
    }

    @Override
    public void execute() {
        if(editor.searches != null){
            editor.currentSearch--;
            if(editor.currentSearch < 0){
                editor.currentSearch = editor.searches.size()-1;
            }
            editor.selectText(editor.searches.get(editor.currentSearch));
            System.out.println(editor.jTextField.getText());
            System.out.println(Arrays.toString(editor.searches.get(editor.currentSearch)));
        }
    }
}
