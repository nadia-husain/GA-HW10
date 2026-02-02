import java.util.Stack;

public class Exercise3 {
    public static void reverseStack(Stack<Integer> stack){
        Stack<Integer> temp1 = new Stack<>();
        Stack<Integer> temp2 = new Stack<>();

        // used temp1 to move all elements so now they are descending order [4,3,2,1]
        while (!stack.isEmpty()) {
            temp1.push(stack.pop());
        }

        // used temp2 because if i directly move it to stack it will become ascending order like it used to be [1,2,3,4]
        while (!temp1.isEmpty()) {
            temp2.push(temp1.pop());
        }

        // now stack is properly reversed [4,3,2,1]
        while (!temp2.isEmpty()) {
            stack.push(temp2.pop());
        }
    }

    public static void main(String[] args) {
        Stack<Integer> stack1 = new Stack<>();
        stack1.push(1);
        stack1.push(2);
        stack1.push(3);
        stack1.push(4);

        System.out.println("Original Stack: " + stack1);
        reverseStack(stack1);
        System.out.println("Reversed Stack: " + stack1);
    }
}
