package editor;

import javax.swing.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.List;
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
        if(!editor.jTextField.getText().isEmpty()){
            Runnable search = () -> {
                String patternString = editor.jTextField.getText();
                String matcherString = editor.textArea.getText();
                List<Integer[]> searches = new ArrayList<>();
                if (useRegEx) {
                    Pattern pattern = Pattern.compile(patternString);
                    Matcher matcher = pattern.matcher(matcherString);
                    while (matcher.find()) {
                        searches.add(new Integer[]{matcher.start(),matcher.end() - matcher.start()});
                    }
                } else {
                    int fromIndex = 0;
                    while (matcherString.indexOf(patternString, fromIndex) != -1) {
                        searches.add(
                                new Integer[]{
                                        matcherString.indexOf(patternString, fromIndex), patternString.length()
                                });
                        fromIndex = matcherString.indexOf(patternString, fromIndex) + patternString.length();
                    }
                }
                if(!searches.isEmpty()) {
                    editor.searches = searches;
                    editor.currentSearch = -1;
                    new NextMatchCommand(editor).execute();
                }
            };
            SwingUtilities.invokeLater(search);
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        useRegEx = e.getStateChange() == ItemEvent.SELECTED;
    }
}
