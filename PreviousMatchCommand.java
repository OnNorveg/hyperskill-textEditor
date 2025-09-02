package editor;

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
            editor.selectText(editor.searches.get(editor.currentSearch),editor.searchLength);
        }
    }
}
