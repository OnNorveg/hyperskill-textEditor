package editor;

public abstract class Command {
    public TextEditor editor;

    Command(TextEditor editor) {
        this.editor = editor;
    }

    public abstract void execute();

}
