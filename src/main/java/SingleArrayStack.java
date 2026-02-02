public class SingleArrayStack {
    private final int maxSize;
    private final char[] stackArray;
    private int top;

    public SingleArrayStack(int s) {
        this.maxSize = s;
        this.stackArray = new char[maxSize];
        top = -1;
    }

    public char push(char data) {
        if (top < maxSize - 1) {
            top++;
            stackArray[top] = data;
            return data;
        }
        return 0;
    }

    public char pop() {
        if (top >= 0) {
            return stackArray[top--];
        }
        return 0;
    }

    public boolean isEmpty() {
        return (top == -1);
    }

    public void checkStack(String exp) {
        char[] chars = exp.toCharArray();
        SingleArrayStack singleArrayStack = new SingleArrayStack(chars.length);

        // push only the brackets
        for (char aChar : chars) {
            if (aChar == '{' || aChar == '(' || aChar == '[') {
                singleArrayStack.push(aChar);
            } else if (aChar == '}' || aChar == ')' || aChar == ']') {
                if (singleArrayStack.isEmpty()) {
                    System.out.println("NOT correct");
                    return;
                }

                char topChar = singleArrayStack.pop();
                // check if topChar matches aChar
                if ((aChar == '}' && topChar != '{') ||
                        (aChar == ')' && topChar != '(') ||
                        (aChar == ']' && topChar != '[')) {
                    System.out.println("NOT correct");
                    return;
                }
            }
        }

        if (singleArrayStack.isEmpty()) {
            System.out.println("Correct");
        } else {
            System.out.println("NOT correct");
        }

    }

    public static void main(String[] args) {
        SingleArrayStack singleArrayStack = new SingleArrayStack(10);
        singleArrayStack.checkStack("([])"); // correct
        singleArrayStack.checkStack("({])"); // not
        singleArrayStack.checkStack("(meow]  hello)"); // not
        singleArrayStack.checkStack("{[meow], (hello)}"); // correct
    }
}
