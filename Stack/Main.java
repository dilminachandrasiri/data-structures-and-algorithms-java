package Stack;
import java.util.Stack;
public class Main  {
    public static void main (String[]args) {

        // stack = LIFO data structure. Last -In First -Out
        // Stack is a class in java.util package. It extends Vector class and implements List interface.
        // Stack class provides methods like push(), pop(), peek(), search() and empty() to perform operations on stack.
        // Stack class is a generic class. It can hold any type of object.
        // Stack class is not synchronized. It is not thread-safe. If multiple threads access a stack concurrently,

        // 1. Create a stack
        Stack<String> stack = new Stack<>();

        // 2. Check if empty
        System.out.println("Is stack empty? " + stack.empty());

        // 3. Push elements
        stack.push("Minecraft");
        stack.push("Skyrim");
        stack.push("DOOM");
        stack.push("Cyberpunk");
        stack.push("The Witcher 3");

        // 4. Check again if empty

        System.out.println("Is stack empty? " + stack.empty()) ;

        // 5. Print entire stack
        System.out.println("Current stack: " + stack);

        // 6. Peek (top element)
        System.out.println("Top element (peek): " + stack.peek());

        // 7. Search for elements
        System.out.println("Position of 'Skyrim': " + stack.search("Skyrim"));
        System.out.println("Position of 'COD': " + stack.search("COD")); // not found → -1

        // 8. Pop elements one by one
        while (!stack.empty()) {
            System.out.println("Popped: " + stack.pop());
            System.out.println("Stack after pop: " + stack);
        }

        // 9. Final check
        System.out.println("Is stack empty at end? " + stack.empty());

    }
}
