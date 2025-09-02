package editor;

public class NextMatchCommand extends Command{

    NextMatchCommand(TextEditor editor) {
        super(editor);
    }

    @Override
    public void execute() {
        if(searches != null){
            if(!currentSearch.hasNext()){
                currentSearch = searches.listIterator();
            }
            editor.selectText(currentSearch.next(),searchLength);
        }
    }
}
