package editor;

import java.util.Arrays;

public class NextMatchCommand extends Command{

    NextMatchCommand(TextEditor editor) {
        super(editor);
    }

    @Override
    public void execute() {
        editor.currentSearch++;
        if(editor.searches != null){
            if(editor.currentSearch >= editor.searches.size()){
                editor.currentSearch = 0;
            }
            editor.selectText(editor.searches.get(editor.currentSearch));
            System.out.println(Arrays.toString(editor.searches.get(editor.currentSearch)));
        }
    }
}
