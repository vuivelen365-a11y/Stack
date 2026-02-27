public class StackExample {
    class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node top;
    public StackExample() {
        top = null;
    }
    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
        System.out.println(value + " pushed into stack.");
    }
    public int pop() {
        if (top == null) {
            throw new RuntimeException("Stack is empty. Cannot perform pop.");
        }
        int removedValue = top.data;
        top = top.next;
        return removedValue;
    }
    public int peek() {

    if (top == null) {
        throw new RuntimeException("Stack is empty. Cannot perform peek.");
    }

    return top.data;
}
    public boolean isEmpty() {

    if (top == null) {
        return true;
    }

    return false;
}
   public void display() {
    if (top == null) {
        System.out.println("Stack is empty.");
        return;
    }
    Node current = top;
    while (current != null) {
        System.out.print(current.data + " -> ");
        current = current.next;
    }

    System.out.println("null");
}
    public static void main(String[] args) {

        StackExample stack = new StackExample();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element: " + stack.peek());

        System.out.println("Popped element: " + stack.pop());

        System.out.println("Is stack empty? " + stack.isEmpty());

        System.out.print("Current stack: ");
        stack.display();
    }
}