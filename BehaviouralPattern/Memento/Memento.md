# Definition
Memento Pattern captures the internal state of an object without violating encapsulation and allows the object to be restored to that state later. It is a behavioral design pattern that provides the ability to restore an object to its previous state (undo via rollback).

# Two different Perspectives: 
```Wide Interface & Narrow Interface concept```: 
The Memento pattern can be implemented using either a wide interface or a narrow interface.

# Wide Interface
In the wide interface approach, the Memento class exposes all the internal state of the Originator object. This allows the caretaker to access and modify the state directly. However, this approach can violate encapsulation and may lead to unintended side effects.

# Applications of Wide Interface
```Game session management```: In a game, the wide interface approach can be used to save the entire state of the game, including player positions, scores, and other relevant data. The caretaker can access and modify the state directly, allowing for easy manipulation of the game state.

```Document editing```: In a document editing application, the wide interface approach can be used to save the entire state of the document, including text content, formatting, and other properties. The caretaker can access and modify the state directly, allowing for easy manipulation of the document state.

# Narrow Interface
In the narrow interface approach, the Memento class only exposes a limited set of methods to access the internal state of the Originator object. This approach maintains encapsulation and prevents the caretaker from modifying the state directly. The caretaker can only request the state from the Memento and restore it to the Originator when needed.

# Applications of Narrow Interface
```Undo/Redo functionality```: In a text editor, the narrow interface approach can be used to implement undo and redo functionality. The Memento class can expose methods to retrieve the previous state of the document, allowing the caretaker to restore it without directly modifying the state.

```Game state management```: In a game, the narrow interface approach can be used to save specific aspects of the game state, such as player health or inventory. The caretaker can request the state from the Memento and restore it when needed, without having access to the entire game state.

# Components of Memento Pattern
1. **Originator**: The object whose state needs to be saved and restored.
2. **Memento**: The object that stores the internal state of the Originator.
3. **Caretaker**: The object that is responsible for storing the Memento but has no access to its internal state.

# UML
```plaintext
Originator(Class) -----> Memento (Wide Interface / Narrow Interface)
Caretaker(Storage Class) <>----- Memento (Wide Interface / Narrow Interface)
```