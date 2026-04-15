// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import java.util.List;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import java.util.ArrayList;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import javax.annotation.Nullable;

public final class FunctionSignature
{
    private static final Tokenizer FUNCTION_TOKENIZER;
    public final String name;
    public final Argument[] args;
    @Nullable
    public final String func;
    
    public FunctionSignature(final String name, final Argument[] args, final String func) {
        this.name = name;
        this.args = args;
        this.func = func;
    }
    
    public static FunctionSignature parse(final String desc) throws InvalidExpressionException {
        try {
            return parse0(desc);
        }
        catch (final InvalidExpressionException iee) {
            throw new InvalidExpressionException("Invalid function signature '" + desc + "'", iee);
        }
        catch (final IllegalStateException ise) {
            throw new IllegalStateException("Very badly broken function signature '" + desc + "'", ise);
        }
    }
    
    private static FunctionSignature parse0(final String desc) throws InvalidExpressionException {
        final Tokenizer t = FunctionSignature.FUNCTION_TOKENIZER;
        String name = null;
        final List<Argument> args = new ArrayList<Argument>();
        int state = 0;
        Class<?> argType = null;
        for (final Tokenizer.Token token : t.tokenizeWithInfo(desc)) {
            if (name == null) {
                if (token.gobbler != TokenizerDefaults.GOBBLER_WORD) {
                    throw new InvalidExpressionException("Expected to find a name, but actually found " + token.text);
                }
                name = token.text;
            }
            else {
                switch (state) {
                    case 0: {
                        if ("(".equals(token.text)) {
                            state = 1;
                            break;
                        }
                        throw new InvalidExpressionException("Expected '(', but found " + token.text);
                    }
                    case 1: {
                        if (")".equals(token.text)) {
                            state = 5;
                            break;
                        }
                        state = 2;
                    }
                    case 2: {
                        argType = NodeTypes.parseType(token.text);
                        state = 3;
                        break;
                    }
                    case 3: {
                        if (token.gobbler == TokenizerDefaults.GOBBLER_WORD) {
                            args.add(new Argument(token.text, argType));
                            state = 4;
                            break;
                        }
                        throw new InvalidExpressionException("Expected to find a name, but actually found " + token.text);
                    }
                    case 4: {
                        if (",".equals(token.text)) {
                            state = 2;
                            break;
                        }
                        if (")".equals(token.text)) {
                            state = 5;
                            break;
                        }
                        throw new InvalidExpressionException("Expected to find either ',' or ')', but found '" + token.text + "'");
                    }
                    case 5: {
                        if ("{".equals(token.text)) {
                            state = 6;
                            break;
                        }
                        throw new InvalidExpressionException("Expected to find either the end of the function signature, or a '{', but found '" + token.text + "'");
                    }
                    default: {
                        throw new IllegalStateException("Unknown state " + state + "!");
                    }
                }
            }
        }
        if (state == 5) {
            return new FunctionSignature(name, args.toArray(new Argument[0]), null);
        }
        if (state != 6) {
            throw new InvalidExpressionException("Missing more tokens!");
        }
        final int idxOpen = desc.indexOf("{");
        final int idxClose = desc.lastIndexOf("}");
        if (!desc.trim().endsWith("}")) {
            throw new InvalidExpressionException("Expected to find '}' at the end of the function!");
        }
        return new FunctionSignature(name, args.toArray(new Argument[0]), desc.substring(idxOpen + 1, idxClose));
    }
    
    static {
        FUNCTION_TOKENIZER = new Tokenizer(new Tokenizer.ITokenizerGobbler[] { TokenizerDefaults.GOBBLER_WORD, TokenizerDefaults.GOBBLER_NON_WHITESPACE, TokenizerDefaults.GOBBLER_DISCARD });
    }
}
