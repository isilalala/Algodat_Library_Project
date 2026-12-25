package algoapi.lib;

public class Aplikasi {

    public static boolean cekKurung(String ekspresi) {
        Stack stack = new Stack();

        for (int i = 0; i < ekspresi.length(); i++) {
            char c = ekspresi.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char buka = (char) stack.pop();
                boolean cocok = (buka == '(' && c == ')')
                             || (buka == '[' && c == ']')
                             || (buka == '{' && c == '}');
                if (!cocok) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    private static int prioritas(char op) {
        if (op == '^') return 3;
        if (op == '*' || op == '/') return 2;
        if (op == '+' || op == '-') return 1;
        return 0;
    }

    public static String infixKePostfix(String infix) {
        Stack stack = new Stack();
        StringBuilder postfix = new StringBuilder();

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);

            if (c == ' ') {
                continue;
            }
            if (Character.isLetterOrDigit(c)) {
                postfix.append(c).append(' ');
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && (char) stack.top() != '(') {
                    postfix.append((char) stack.pop()).append(' ');
                }
                if (!stack.isEmpty()) stack.pop();
            } else {
                while (!stack.isEmpty() && (char) stack.top() != '('
                        && (prioritas((char) stack.top()) > prioritas(c)
                        || (prioritas((char) stack.top()) == prioritas(c) && c != '^'))) {
                    postfix.append((char) stack.pop()).append(' ');
                }
                stack.push(c);
            }
        }
        while (!stack.isEmpty()) {
            postfix.append((char) stack.pop()).append(' ');
        }
        return postfix.toString().trim();
    }

    public static int hitungPostfix(String postfix) {
        Stack stack = new Stack();
        String[] token = postfix.trim().split("\\s+");

        for (String t : token) {
            if (Character.isDigit(t.charAt(0))) {
                stack.push(Integer.parseInt(t));
            } else {
                int operand2 = (int) stack.pop();
                int operand1 = (int) stack.pop();
                int hasil = 0;

                switch (t.charAt(0)) {
                    case '+': hasil = operand1 + operand2; break;
                    case '-': hasil = operand1 - operand2; break;
                    case '*': hasil = operand1 * operand2; break;
                    case '/': hasil = operand1 / operand2; break;
                    case '^': hasil = (int) Math.pow(operand1, operand2); break;
                }
                stack.push(hasil);
            }
        }
        return (int) stack.pop();
    }

    public static boolean cekPalindrom(String teks) {
        teks = teks.toLowerCase().replace(" ", "");

        Stack stack = new Stack();
        Queue queue = new Queue();

        for (int i = 0; i < teks.length(); i++) {
            char c = teks.charAt(i);
            stack.push(c);
            queue.add(c);
        }

        while (!stack.isEmpty()) {
            if ((char) stack.pop() != (char) queue.remove()) {
                return false;
            }
        }
        return true;
    }
}