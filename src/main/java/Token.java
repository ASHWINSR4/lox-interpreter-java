public class Token {
    final TokenType type; //  what kind
    final String lexeme;  //  the actual text
    final Object literal;  //  its value

    public Token(TokenType type, String lexeme, Object literal) {
        this.type = type;
        this.lexeme = lexeme;
        this.literal = literal;
    }

    public String toString() {
        return type + " " + lexeme + " " + literal;
    }
}