// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import java.util.Iterator;
import java.util.function.BiFunction;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public class Tokenizer
{
    public static final char END_OF_LINE = '\n';
    private final List<ITokenizerGobbler> tokenizers;
    
    public Tokenizer(final List<ITokenizerGobbler> tokenizers) {
        this.tokenizers = new ArrayList<ITokenizerGobbler>(tokenizers);
    }
    
    public Tokenizer(final ITokenizerGobbler... tokenizers) {
        this(Arrays.asList(tokenizers));
    }
    
    public String[] tokenize(final String src) throws InvalidExpressionException {
        return this.tokenizeInternal(src, (str, g) -> str, new String[0]);
    }
    
    public Token[] tokenizeWithInfo(final String src) throws InvalidExpressionException {
        return this.tokenizeInternal(src, Token::new, new Token[0]);
    }
    
    private <T> T[] tokenizeInternal(final String src, final BiFunction<String, ITokenizerGobbler, T> fn, final T[] array) throws InvalidExpressionException {
        final List<T> tokens = new ArrayList<T>();
        int index = 0;
        while (index < src.length()) {
            final int contextStart = index;
            final ITokenizingContext ctx = ITokenizingContext.createFromString(contextStart, src);
            boolean consumed = false;
            for (final ITokenizerGobbler token : this.tokenizers) {
                final TokenResult res = token.tokenizePart(ctx);
                if (res == ResultSpecific.IGNORE) {
                    continue;
                }
                if (res == ResultSpecific.INVALID) {
                    throw new InvalidExpressionException("Invalid src \"" + ctx.get(10).replace("\n", "\\n") + "\"");
                }
                if (res instanceof ResultInvalid) {
                    throw new InvalidExpressionException("Invalid src \"" + ctx.get(((ResultInvalid)res).length).replace("\n", "\\n") + "\"");
                }
                if (res instanceof ResultDiscard) {
                    final int discardLength = ((ResultDiscard)res).length;
                    index += discardLength;
                    consumed = true;
                    break;
                }
                if (res instanceof ResultConsume) {
                    final int consumedLength = ((ResultConsume)res).length;
                    final String at = ctx.get(consumedLength);
                    tokens.add(fn.apply(at, token));
                    index += consumedLength;
                    consumed = true;
                    break;
                }
            }
            if (!consumed) {
                throw new InvalidExpressionException("Did not consume:" + ctx.get(50));
            }
        }
        return tokens.toArray(array);
    }
    
    @FunctionalInterface
    public interface ITokenizingContext
    {
        String get(final int p0, final int p1);
        
        default String get(final int length) {
            return this.get(0, length);
        }
        
        default char getCharAt(final int rel) {
            return this.get(rel, rel + 1).charAt(0);
        }
        
        default ITokenizingContext createFromString(final String src) {
            return createFromString(0, src);
        }
        
        default ITokenizingContext createFromString(final int contextStart, final String src) {
            return (relStart, relEnd) -> {
                final int start = contextStart + relStart;
                final int end = contextStart + relEnd;
                final int stringEnd = src.length();
                final StringBuilder gotten = new StringBuilder(src.substring(start, Math.min(end, stringEnd)));
                while (gotten.length() < end - start) {
                    gotten.append('\n');
                }
                return gotten.toString();
            };
        }
    }
    
    public enum ResultSpecific implements TokenResult
    {
        IGNORE, 
        INVALID;
    }
    
    public static class ResultInvalid implements TokenResult
    {
        public final int length;
        
        public ResultInvalid(final int length) {
            this.length = length;
        }
    }
    
    public static class ResultConsume implements TokenResult
    {
        public static final ResultConsume ONE;
        public static final ResultConsume TWO;
        public final int length;
        
        public ResultConsume(final int length) {
            this.length = length;
        }
        
        static {
            ONE = new ResultConsume(1);
            TWO = new ResultConsume(2);
        }
    }
    
    public static class ResultDiscard implements TokenResult
    {
        public static final ResultDiscard SINGLE;
        public final int length;
        
        public ResultDiscard(final int length) {
            this.length = length;
        }
        
        static {
            SINGLE = new ResultDiscard(1);
        }
    }
    
    public static final class Token
    {
        public final String text;
        public final ITokenizerGobbler gobbler;
        
        public Token(final String text, final ITokenizerGobbler gobbler) {
            this.text = text;
            this.gobbler = gobbler;
        }
    }
    
    @FunctionalInterface
    public interface ITokenizerGobbler
    {
        TokenResult tokenizePart(final ITokenizingContext p0);
    }
    
    public interface TokenResult
    {
    }
}
