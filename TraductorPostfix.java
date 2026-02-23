public class TraductorPostfix {

    public String convertir(String infix, IStack<T> stack) {

        StringBuilder postfix = new StringBuilder();

        stack.push('#');

        for (int i = 0; i < infix.length(); i++) {

            char ch = infix.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                postfix.append(ch);
            }

            else if (ch == '(') {
                stack.push(ch);
            }

            else if (ch == '^') {
                stack.push(ch);
            }

            else if (ch == ')') {

                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix.append(stack.pop());
                }

                stack.pop(); // quitar (
            }

            else {

                while (!stack.isEmpty() &&
                        precedencia(ch) <= precedencia(stack.peek())) {

                    postfix.append(stack.pop());
                }

                stack.push(ch);
            }
        }

        while (!stack.isEmpty() && stack.peek() != '#') {
            postfix.append(stack.pop());
        }

        return postfix.toString();
    }

    private int precedencia(char op) {

        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
            default:
                return 0;
        }
    }
}
