package BehaviouralPattern.Memento.WideInterface.TextEditor;

import java.util.Stack;

// Memento Pattern example with Wide Interface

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

    public Memento save() {
        return new Memento(content);
    }

    public void restore(Memento memento) {
        this.content = memento.getContent();
    }
}

class Memento { // Memento
    private final String content;

    public Memento(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }
}

class Caretaker { // Caretaker
    private Stack<Memento> undoStack = new Stack<>();

    public void saveState(TextEditor editor) {
        Memento memento = editor.save();
        undoStack.push(memento);    
    }

    public void restoreState(TextEditor editor) {
        if (!undoStack.isEmpty()) {
            Memento memento = undoStack.pop();
            editor.restore(memento);
        }
    }
}


