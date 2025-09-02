package editor;

public class PreviousMatchCommand extends Command{

    PreviousMatchCommand(TextEditor editor) {
        super(editor);
    }

    @Override
    public void execute() {
        if(searches != null){
            if(!currentSearch.hasPrevious()){
                currentSearch = searches.listIterator();
            }
            editor.selectText(currentSearch.previous(),searchLength);
        }
    }
}
