// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript;

import stanhebben.zenscript.parser.NFA;
import stanhebben.zenscript.parser.Token;
import java.io.StringReader;
import java.io.IOException;
import java.io.Reader;
import stanhebben.zenscript.parser.CompiledDFA;
import java.util.HashMap;
import stanhebben.zenscript.parser.TokenStream;

public class ZenTokener extends TokenStream
{
    public static final int T_ID = 1;
    public static final int T_INTVALUE = 2;
    public static final int T_FLOATVALUE = 3;
    public static final int T_STRINGVALUE = 4;
    public static final int T_AOPEN = 5;
    public static final int T_ACLOSE = 6;
    public static final int T_SQBROPEN = 7;
    public static final int T_SQBRCLOSE = 8;
    public static final int T_DOT2 = 9;
    public static final int T_DOT = 10;
    public static final int T_COMMA = 11;
    public static final int T_PLUSASSIGN = 12;
    public static final int T_PLUS = 13;
    public static final int T_MINUSASSIGN = 14;
    public static final int T_MINUS = 15;
    public static final int T_MULASSIGN = 16;
    public static final int T_MUL = 17;
    public static final int T_DIVASSIGN = 18;
    public static final int T_DIV = 19;
    public static final int T_MODASSIGN = 20;
    public static final int T_MOD = 21;
    public static final int T_ORASSIGN = 22;
    public static final int T_OR = 23;
    public static final int T_OR2 = 40;
    public static final int T_ANDASSIGN = 24;
    public static final int T_AND2 = 41;
    public static final int T_AND = 25;
    public static final int T_XORASSIGN = 26;
    public static final int T_XOR = 27;
    public static final int T_QUEST = 28;
    public static final int T_COLON = 29;
    public static final int T_BROPEN = 30;
    public static final int T_BRCLOSE = 31;
    public static final int T_TILDEASSIGN = 45;
    public static final int T_TILDE = 32;
    public static final int T_SEMICOLON = 33;
    public static final int T_LTEQ = 34;
    public static final int T_LT = 35;
    public static final int T_GTEQ = 36;
    public static final int T_GT = 37;
    public static final int T_EQ = 38;
    public static final int T_ASSIGN = 39;
    public static final int T_NOTEQ = 42;
    public static final int T_NOT = 43;
    public static final int T_DOLLAR = 44;
    public static final int T_ANY = 99;
    public static final int T_BOOL = 100;
    public static final int T_BYTE = 101;
    public static final int T_SHORT = 102;
    public static final int T_INT = 103;
    public static final int T_LONG = 104;
    public static final int T_FLOAT = 105;
    public static final int T_DOUBLE = 106;
    public static final int T_STRING = 107;
    public static final int T_FUNCTION = 108;
    public static final int T_IN = 109;
    public static final int T_VOID = 110;
    public static final int T_AS = 120;
    public static final int T_VERSION = 121;
    public static final int T_IF = 122;
    public static final int T_ELSE = 123;
    public static final int T_FOR = 124;
    public static final int T_RETURN = 125;
    public static final int T_VAR = 126;
    public static final int T_VAL = 127;
    public static final int T_WHILE = 128;
    public static final int T_BREAK = 129;
    public static final int T_CONTINUE = 130;
    public static final int T_NULL = 140;
    public static final int T_TRUE = 141;
    public static final int T_FALSE = 142;
    public static final int T_IMPORT = 160;
    public static final int T_GLOBAL = 666;
    public static final int T_STATIC = 667;
    public static final int T_INSTANCEOF = 668;
    public static final int T_ZEN_CLASS = 123456789;
    public static final int T_ZEN_CONSTRUCTOR = 987654321;
    private static final HashMap<String, Integer> KEYWORDS;
    private static final String[] REGEXPS;
    private static final int[] FINALS;
    private static final CompiledDFA DFA;
    public final boolean ignoreBracketErrors;
    private final IZenCompileEnvironment environment;
    
    public ZenTokener(final Reader contents, final IZenCompileEnvironment environment, final String fileNameFallback, final boolean ignoreBracketErrors) throws IOException {
        super(contents, ZenTokener.DFA, fileNameFallback);
        this.ignoreBracketErrors = ignoreBracketErrors;
        this.environment = environment;
    }
    
    public ZenTokener(final String contents, final IZenCompileEnvironment environment, final String fileNameFallback, final boolean ignoreBracketErrors) throws IOException {
        super(new StringReader(contents), ZenTokener.DFA, "");
        this.ignoreBracketErrors = ignoreBracketErrors;
        this.environment = environment;
    }
    
    public IZenCompileEnvironment getEnvironment() {
        return this.environment;
    }
    
    public Token process(final Token token) {
        if (token.getType() == 1 && ZenTokener.KEYWORDS.containsKey(token.getValue())) {
            return new Token(token.getValue(), ZenTokener.KEYWORDS.get(token.getValue()), token.getPosition());
        }
        return token;
    }
    
    static {
        REGEXPS = new String[] { "#[^\n]*[\n\\e]", "//[^\n]*[\n\\e]", "/\\*[^\\*]*(\\*|\\*[^/\\*][^\\*]*)*\\*/", "[ \t\r\n]*", "[a-zA-Z_][a-zA-Z_0-9]*", "\\-?(0|[1-9][0-9]*)\\.[0-9]+([eE][\\+\\-]?[0-9]+)?[fFdD]?", "\\-?(0|[1-9][0-9]*)", "0x[A-Fa-f0-9]*", "\"([^\"\\\\]|\\\\(['\"\\\\/bfnrt]|u[0-9a-fA-F]{4}))*\"", "'([^'\\\\]|\\\\(['\"\\\\/bfnrt]|u[0-9a-fA-F]{4}))*'", "\\{", "\\}", "\\[", "\\]", "\\.\\.", "\\.", ",", "\\+=", "\\+", "\\-=", "\\-", "\\*=", "\\*", "/=", "/", "%=", "%", "\\|=", "\\|\\|", "\\|", "&=", "&&", "&", "\\^=", "\\^", "\\?", ":", "\\(", "\\)", "~=", "~", ";", "<=", "<", ">=", ">", "==", "=", "!=", "!", "$" };
        FINALS = new int[] { -1, -1, -1, -1, 1, 3, 2, 2, 4, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 40, 23, 24, 41, 25, 26, 27, 28, 29, 30, 31, 45, 32, 33, 34, 35, 36, 37, 38, 39, 42, 43, 44 };
        DFA = new NFA(ZenTokener.REGEXPS, ZenTokener.FINALS).toDFA().optimize().compile();
        (KEYWORDS = new HashMap<String, Integer>()).put("any", 99);
        ZenTokener.KEYWORDS.put("bool", 100);
        ZenTokener.KEYWORDS.put("byte", 101);
        ZenTokener.KEYWORDS.put("short", 102);
        ZenTokener.KEYWORDS.put("int", 103);
        ZenTokener.KEYWORDS.put("long", 104);
        ZenTokener.KEYWORDS.put("float", 105);
        ZenTokener.KEYWORDS.put("double", 106);
        ZenTokener.KEYWORDS.put("string", 107);
        ZenTokener.KEYWORDS.put("function", 108);
        ZenTokener.KEYWORDS.put("in", 109);
        ZenTokener.KEYWORDS.put("has", 109);
        ZenTokener.KEYWORDS.put("void", 110);
        ZenTokener.KEYWORDS.put("as", 120);
        ZenTokener.KEYWORDS.put("version", 121);
        ZenTokener.KEYWORDS.put("if", 122);
        ZenTokener.KEYWORDS.put("else", 123);
        ZenTokener.KEYWORDS.put("for", 124);
        ZenTokener.KEYWORDS.put("return", 125);
        ZenTokener.KEYWORDS.put("var", 126);
        ZenTokener.KEYWORDS.put("val", 127);
        ZenTokener.KEYWORDS.put("global", 666);
        ZenTokener.KEYWORDS.put("static", 667);
        ZenTokener.KEYWORDS.put("instanceof", 668);
        ZenTokener.KEYWORDS.put("while", 128);
        ZenTokener.KEYWORDS.put("break", 129);
        ZenTokener.KEYWORDS.put("continue", 130);
        ZenTokener.KEYWORDS.put("null", 140);
        ZenTokener.KEYWORDS.put("true", 141);
        ZenTokener.KEYWORDS.put("false", 142);
        ZenTokener.KEYWORDS.put("import", 160);
        ZenTokener.KEYWORDS.put("frigginClass", 123456789);
        ZenTokener.KEYWORDS.put("frigginConstructor", 987654321);
        ZenTokener.KEYWORDS.put("zenClass", 123456789);
        ZenTokener.KEYWORDS.put("zenConstructor", 987654321);
    }
}
