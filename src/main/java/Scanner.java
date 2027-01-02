import java.util.ArrayList;
import java.util.List;

public class Scanner {
    private final String source;
    private final List<Token> tokens = new ArrayList<>();


    public Scanner(String source) {
        this.source = source;
    }

    boolean hadError = false;

    public List<Token> ScanTokens(){

        for(int i = 0;i<source.length();i++){
            char c = source.charAt(i);
            switch (c) {
                case '(':
                    add(TokenType.LEFT_PAREN, c);
                    break;
                case ')':
                    add(TokenType.RIGHT_PAREN, c);
                    break;
                case '{':
                    add(TokenType.LEFT_BRACE, c);
                    break;
                case '}':
                    add(TokenType.RIGHT_BRACE, c);
                    break;
                case ',':
                    add(TokenType.COMMA, c);
                    break;
                case '.':
                    add(TokenType.DOT, c);
                    break;
                case '-':
                    add(TokenType.MINUS, c);
                    break;
                case '+':
                    add(TokenType.PLUS, c);
                    break;
                case ';':
                    add(TokenType.SEMICOLON, c);
                    break;
                case '*':
                    add(TokenType.STAR, c);
                    break;
                case '=':
                    if(i+1<source.length() && source.charAt(i+1) == '='){
                        add(TokenType.EQUAL_EQUAL, c);
                        i++;
                    } else {
                        add(TokenType.EQUAL, c);
                    }
                    break;

                case '!':
                    if (i + 1 < source.length() && source.charAt(i + 1) == '=') {
                        tokens.add(new Token(TokenType.BANG_EQUAL, "!=", null));
                        i++;
                    } else {
                        add(TokenType.BANG, c);
                    }
                    break;

                case '<':
                    if (i + 1 < source.length() && source.charAt(i + 1) == '=') {
                        tokens.add(new Token(TokenType.LESS_EQUAL, "<=", null));
                        i++;
                    } else {
                        add(TokenType.LESS, c);
                    }
                    break;

                case '>':
                    if (i + 1 < source.length() && source.charAt(i + 1) == '=') {
                        tokens.add(new Token(TokenType.GREATER_EQUAL, ">=", null));
                        i++;
                    } else {
                        add(TokenType.GREATER, c);
                    }
                    break;

                case '/':
                    if (i + 1 < source.length() && source.charAt(i + 1) == '/') {
                        while (i + 1 < source.length() && source.charAt(i + 1) != '\n') {
                            i++;
                        }
                    } else {
                        add(TokenType.SLASH, c);
                    }
                    break;
                case ' ':
                case '\t':
                case '\r':
                case '\n':
                    break;

                default:
                    System.err.println("[line 1] Error: Unexpected character: " + c);
                    hadError = true;
                    break;
            }
        }


        tokens.add(new Token(TokenType.EOF, "", null));
        return  tokens;
    }

    private void add(TokenType type,  char c){
        tokens.add(new Token(type, String.valueOf(c), null));
    }


}
