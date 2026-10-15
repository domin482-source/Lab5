package cs1632;

import java.io.IOException;
import java.util.ArrayList;

public class Main {
    private static Boolean endsSequence(Token tok) {
        if (tok == null) return true;
        if (tok instanceof OpToken) {
            if (((OpToken) tok).getOperator() == ';') return true;
            if (((OpToken) tok).getOperator() == '.') return true;
        }
        return false;
    }
    private static ArrayList<Token> getNextSequence(Tokenizer toknizr) throws IOException {
        ArrayList<Token> tokens = new ArrayList<>();
        Token tok;
        do {
            tok = toknizr.nextToken();
            if (tok != null) tokens.add(tok);
        } while (!endsSequence(tok));
        if (tok == null) return null;
        if (tok instanceof OpToken) {
            if (((OpToken) tok).getOperator() == '.') {
                return null;
            }
        }
        return tokens;
    }

    public static boolean isInteger(String s){
        try{
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static String operate(String f, String s, String o){
        int first = Integer.parseInt(f);
        int second = Integer.parseInt(s);
        int res = 0;
        if (o.equals('+')){
            res = (first + second);
        } else if (o.equals('-')) {
            res = (first - second);
        } else if (o.equals('*')) {
            res = (first * second);
        } else if (o.equals('/')) {
            res = (first / second);
        }
        return Integer.toString(res);
    }

    public static void main(String[] args) {
        ArrayList<Token> tokenSequence;
        try {
            Tokenizer myScanner = new Tokenizer(System.in);
            ArrayList<Token> postfixSequence = null;
            do {
                System.out.print("Equation: ");
                tokenSequence = getNextSequence(myScanner);
                if (tokenSequence != null) {


                    // Replace the code starting here with code to evaluate the expression
                    System.out.print("Result: ");
                    Stack<Token> tokenStack = new Stack<>();
                    for (Token tok : tokenSequence) {
                        tokenStack.push(tok);
                    }

                        /*
                        Semantics

                        is token an operator or number
                        if it's a number, push it and move on
                        if it's an operator, grab the numbers it acts on and calculate a
                        result to push based on the operator
                        repeat until the stack only has a semicolon and a final result
                        print final result
                         */



                    while (!tokenStack.isEmpty()) {
                        for (Token tok : tokenSequence) {
                            if (isInteger(tok.getTokenString())) {
                                tokenStack.push(tok);
                            } else {
                                String first = tokenStack.pop().getTokenString();
                                String second = tokenStack.pop().getTokenString();

                                tokenStack.push(new Token(operate(first, second, tok.getTokenString())));

                            }

                        }

                    }
                }


                System.out.println();
                // End where to replace
            }
        } while (tokenSequence != null) ;
    }
        catch (IOException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}