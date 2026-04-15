// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import java.util.ArrayList;
import java.util.List;

public class TokenizerDefaults
{
    public static final Tokenizer.ITokenizerGobbler GOBBLER_QUOTE;
    private static final String[] MATH_OPS_2_CHAR;
    public static final Tokenizer.ITokenizerGobbler GOBBLER_MATH_OPERATOR;
    public static final Tokenizer.ITokenizerGobbler GOBBLER_HEXADECIMAL;
    public static final Tokenizer.ITokenizerGobbler GOBBLER_NUMBER;
    public static final Tokenizer.ITokenizerGobbler GOBBLER_WORD;
    public static final Tokenizer.ITokenizerGobbler GOBBLER_NON_WHITESPACE;
    public static final Tokenizer.ITokenizerGobbler GOBBLER_DISCARD;
    
    public static List<Tokenizer.ITokenizerGobbler> createParts() {
        final List<Tokenizer.ITokenizerGobbler> list = new ArrayList<Tokenizer.ITokenizerGobbler>();
        list.add(TokenizerDefaults.GOBBLER_QUOTE);
        list.add(TokenizerDefaults.GOBBLER_MATH_OPERATOR);
        list.add(TokenizerDefaults.GOBBLER_HEXADECIMAL);
        list.add(TokenizerDefaults.GOBBLER_NUMBER);
        list.add(TokenizerDefaults.GOBBLER_WORD);
        list.add(TokenizerDefaults.GOBBLER_NON_WHITESPACE);
        list.add(TokenizerDefaults.GOBBLER_DISCARD);
        return list;
    }
    
    public static Tokenizer createTokenizer() {
        return new Tokenizer(createParts());
    }
    
    static {
        GOBBLER_QUOTE = (ctx -> {
            int length = 1;
            final char type = ctx.getCharAt(0);
            if (type != '\'' && type != '\"') {
                return Tokenizer.ResultSpecific.IGNORE;
            }
            else {
                while (true) {
                    final char c = ctx.getCharAt(length);
                    if (c == '\\') {
                        ++length;
                    }
                    else if (c == type) {
                        return new Tokenizer.ResultConsume(length + 1);
                    }
                    else if (c == '\n') {
                        return new Tokenizer.ResultInvalid(length + 1);
                    }
                    ++length;
                }
            }
        });
        MATH_OPS_2_CHAR = new String[] { "||", "&&", "<=", ">=", "==", "!=", "<<", ">>" };
        GOBBLER_MATH_OPERATOR = (ctx -> {
            final String possible = ctx.get(2);
            final String[] math_OPS_2_CHAR = TokenizerDefaults.MATH_OPS_2_CHAR;
            final int length2 = math_OPS_2_CHAR.length;
            int i = 0;
            while (i < length2) {
                final String s = math_OPS_2_CHAR[i];
                if (s.equals(possible)) {
                    return Tokenizer.ResultConsume.TWO;
                }
                else {
                    ++i;
                }
            }
            return Tokenizer.ResultSpecific.IGNORE;
        });
        GOBBLER_HEXADECIMAL = (ctx -> {
            if ("0x".equals(ctx.get(2))) {
                int size = 2;
                while (true) {
                    final char c2 = ctx.getCharAt(size);
                    if ('_' == c2 || (c2 >= '0' && c2 <= '9') || (c2 >= 'a' && c2 <= 'f') || (c2 >= 'A' && c2 <= 'F')) {
                        ++size;
                    }
                    else {
                        break;
                    }
                }
                if (size > 2) {
                    return new Tokenizer.ResultConsume(size);
                }
                else {
                    return Tokenizer.ResultSpecific.IGNORE;
                }
            }
            else {
                return Tokenizer.ResultSpecific.IGNORE;
            }
        });
        GOBBLER_NUMBER = (ctx -> {
            int j = 0;
            int dot = -1;
            while (true) {
                final char c3 = ctx.getCharAt(j);
                if (c3 == '.') {
                    if (dot >= 0) {
                        break;
                    }
                    else {
                        dot = j;
                    }
                }
                else if (!Character.isDigit(c3)) {
                    break;
                }
                ++j;
            }
            if (j == 0) {
                return Tokenizer.ResultSpecific.IGNORE;
            }
            else {
                final boolean digitsBeforeDot = dot > 0;
                final boolean digitsAfterDot = j > dot + 1;
                if (digitsBeforeDot) {
                    if (digitsAfterDot) {
                        return new Tokenizer.ResultConsume(j);
                    }
                    else {
                        return new Tokenizer.ResultConsume(j - 1);
                    }
                }
                else if (digitsAfterDot) {
                    return new Tokenizer.ResultConsume(j);
                }
                else {
                    return Tokenizer.ResultSpecific.IGNORE;
                }
            }
        });
        GOBBLER_WORD = (ctx -> {
            int k = 0;
            while (true) {
                final char c4 = ctx.getCharAt(k);
                if (k == 0) {
                    if (c4 != '.' && !Character.isJavaIdentifierStart(c4)) {
                        break;
                    }
                }
                else if (!Character.isJavaIdentifierPart(c4)) {
                    break;
                }
                ++k;
            }
            Tokenizer.ResultSpecific ignore = null;
            if (k == 0) {
                ignore = Tokenizer.ResultSpecific.IGNORE;
            }
            else {
                new(alexiil.mc.mod.load.repackage.buildcraft.lib.expression.Tokenizer.ResultConsume.class)();
                new Tokenizer.ResultConsume(k);
            }
            return ignore;
        });
        GOBBLER_NON_WHITESPACE = (ctx -> {
            final char c5 = ctx.getCharAt(0);
            if (c5 == '\n') {
                return Tokenizer.ResultSpecific.IGNORE;
            }
            else if (Character.isWhitespace(c5)) {
                return Tokenizer.ResultSpecific.IGNORE;
            }
            else {
                return Tokenizer.ResultConsume.ONE;
            }
        });
        GOBBLER_DISCARD = (ctx -> Tokenizer.ResultDiscard.SINGLE);
    }
}
