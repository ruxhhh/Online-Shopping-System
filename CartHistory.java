
package datastructures;

public class CartHistory {
    // Node class for stack
    private class HistoryNode {
        String action;
        HistoryNode next;

        HistoryNode(String action) {
            this.action = action;
            this.next = null;
        }
    }
    private HistoryNode top;
    private int size;

    public CartHistory() {
        try {
            this.top = null;
            this.size = 0;
        } catch (Exception e) {
            System.out.println("⚠️ Error initializing CartHistory: " + e.getMessage());
        }
    }

    // Push action to stack
    public void push(String action) {

        try {
            if (action == null || action.trim().isEmpty()) { throw new IllegalArgumentException("Action cannot be null or empty."); }
            HistoryNode newNode = new HistoryNode(action);
            newNode.next = top;
            top = newNode;
            size++;
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while pushing history.");
        }
    }
    // Pop action from stack (Undo)
    public String pop() {
        try {
            if (isEmpty()) {
                System.out.println("⚠️ Cannot undo. History is empty.");
                return null;
            }
            String action = top.action;
            top = top.next;
            size--;
            return action;
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while popping history.");
            return null;
        }
    }

    // Peek top action
    public String peek() {
        try {
            if (isEmpty()) {
                System.out.println("⚠️ No actions available in history.");
                return null;
            }
            return top.action;
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while peeking history.");
            return null;
        }
    }

    // Display history
    public void displayHistory() {
        try {
            System.out.println("\n📜 CART HISTORY:");
            System.out.println("═".repeat(60));
            if (isEmpty()) {
                System.out.println("No history available!");
            } else {
                HistoryNode current = top;
                int count = 1;
                while (current != null) {
                    if (current.action != null) {
                        System.out.println(count + ". " + current.action);
                    } else {
                        System.out.println(count + ". (Unknown Action)");
                    }
                    current = current.next;
                    count++;
                }
            }
            System.out.println("═".repeat(60));
        } catch (Exception e) {
            System.out.println("⚠️ Error displaying cart history.");
        }
    }

    // Check if stack is empty
    public boolean isEmpty() {
        try {
            return top == null;
        } catch (Exception e) {
            System.out.println("⚠️ Error checking history status.");
            return true;
        }
    }

    // Get size of stack
    public int getSize() {
        try {
            return size;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving history size.");
            return 0;
        }
    }
}