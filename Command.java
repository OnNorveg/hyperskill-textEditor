package editor;

import java.util.List;
import java.util.ListIterator;

public abstract class Command {
    public TextEditor editor;
    List<Integer> searches;
    ListIterator<Integer> currentSearch;
    int searchLength = 0;

    Command(TextEditor editor) {
        this.editor = editor;
    }

    void addsearch(List<Integer> searches){
        this.searches = searches;
        currentSearch = searches.listIterator();
    }

    public abstract void execute();

}
