package BehaviouralPattern.Memento.NarrowInterface.TextEditor;

import java.util.Stack;

// Memento Pattern example with Narrow Interface

public class TextEditorMain {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        Caretaker caretaker = new Caretaker();

        editor.setContent("Hello System Design Learner!");
        System.out.println(editor.getContent() + " We are saving this state: ");
        caretaker.saveState(editor);
        System.out.println("Current Content: " + editor.getContent());
        editor.setContent("Currently we are learning low level system design and we are not saving this state.");
        System.out.println("Newly added Content: " + editor.getContent());
        System.out.println("Restoring previous state: ");
        caretaker.restoreState(editor);
        System.out.println("Current Content: " + editor.getContent());
    }
}

class TextEditor { // Originator
    private String content;

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public TextEditorMemento save() {
        return new Memento(content);
    }

    public void restore(TextEditorMemento memento) {
        if (memento instanceof Memento m){
            this.content = m.getContent();
        }
    }

    private static class Memento implements TextEditorMemento { // Memento
        private final String content;

        private Memento(String content) {
            this.content = content;
        }

        public String getContent() {
            return content;
        }
    }

}

interface TextEditorMemento { // Memento
}

class Caretaker { // Caretaker
    private Stack<TextEditorMemento> undoStack = new Stack<>();

    public void saveState(TextEditor editor) {
        TextEditorMemento memento = editor.save();
        undoStack.push(memento);
    }

    public void restoreState(TextEditor editor) {
        if (!undoStack.isEmpty()) {
            TextEditorMemento memento = undoStack.pop();
            editor.restore(memento);
        }
    }
}