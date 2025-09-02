package editor;

import javax.swing.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SearchCommand extends Command implements ItemListener {

    boolean useRegEx;

    SearchCommand(TextEditor editor) {
        super(editor);
        useRegEx = false;
    }

    @Override
    public void execute() {
        Runnable search = new Runnable() {
            @Override
            public void run() {
                String patternString = editor.jTextField.getText();
                String matcherString = editor.textArea.getText();
                List<Integer> searches = new ArrayList<>();
                if(useRegEx){
                    Pattern pattern = Pattern.compile(patternString);
                    Matcher matcher = pattern.matcher(matcherString);
                    while (matcher.find()){
                        searches.add(matcher.start());
                    }
                    searchLength = matcher.group().length();
                }else{
                    int fromIndex = 0;
                    while (matcherString.indexOf(patternString,fromIndex) != -1){
                        searches.add(matcherString.indexOf(patternString,fromIndex));
                        fromIndex = matcherString.indexOf(patternString,fromIndex) + patternString.length();
                    }
                    searchLength = patternString.length();
                }
                addsearch(searches);
                new NextMatchCommand(editor).execute();
            }
        };
        SwingUtilities.invokeLater(search);
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        useRegEx = e.getStateChange() == ItemEvent.SELECTED;
    }
}
