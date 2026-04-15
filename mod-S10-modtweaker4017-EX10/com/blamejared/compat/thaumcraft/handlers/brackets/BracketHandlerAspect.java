// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thaumcraft.handlers.brackets;

import java.util.HashMap;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import com.blamejared.compat.thaumcraft.handlers.aspects.CTAspect;
import com.blamejared.compat.thaumcraft.handlers.aspects.CTAspectStack;
import java.util.function.BiConsumer;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.type.natives.IJavaMethod;
import thaumcraft.api.aspects.Aspect;
import java.util.Map;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 100)
@ZenRegister
@ModOnly("thaumcraft")
public class BracketHandlerAspect implements IBracketHandler
{
    private static final Map<String, Aspect> aspects;
    private final IJavaMethod method;
    
    public BracketHandlerAspect() {
        this.method = CraftTweakerAPI.getJavaMethod((Class)BracketHandlerAspect.class, "getAspect", new Class[] { String.class });
    }
    
    public static void rebuildRegistry() {
        BracketHandlerAspect.aspects.clear();
        Aspect.aspects.forEach(BracketHandlerAspect.aspects::put);
    }
    
    public static CTAspectStack getAspect(final String name) {
        return new CTAspectStack(new CTAspect(Aspect.aspects.get(name)), 1);
    }
    
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        int fromIndex = 0;
        final int toIndex = tokens.size();
        if (tokens.size() > 2 && tokens.get(0).getValue().equals("aspect") && tokens.get(1).getValue().equals(":")) {
            fromIndex = 2;
        }
        return this.find(environment, tokens, fromIndex, toIndex);
    }
    
    private IZenSymbol find(final IEnvironmentGlobal environment, final List<Token> tokens, final int startIndex, final int endIndex) {
        final StringBuilder valueBuilder = new StringBuilder();
        for (int i = startIndex; i < endIndex; ++i) {
            final Token token = tokens.get(i);
            valueBuilder.append(token.getValue());
        }
        final String name = valueBuilder.toString();
        if (!BracketHandlerAspect.aspects.containsKey(name)) {
            rebuildRegistry();
        }
        if (BracketHandlerAspect.aspects.containsKey(name)) {
            return position -> new ExpressionCallStatic(position, environment, this.method, new Expression[] { (Expression)new ExpressionString(position, valueBuilder.toString()) });
        }
        return null;
    }
    
    static {
        aspects = new HashMap<String, Aspect>();
    }
}
