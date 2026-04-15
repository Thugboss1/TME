// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.gas;

import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import mekanism.api.gas.GasRegistry;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.item.IngredientAny;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.symbols.IZenSymbol;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 100)
@ZenRegister
public class GasBracketHandler implements IBracketHandler
{
    private final IZenSymbol symbolAny;
    private final IJavaMethod method;
    
    public GasBracketHandler() {
        this.symbolAny = CraftTweakerAPI.getJavaStaticFieldSymbol((Class)IngredientAny.class, "INSTANCE");
        this.method = CraftTweakerAPI.getJavaMethod((Class)GasBracketHandler.class, "getGas", new Class[] { String.class });
    }
    
    public static IGasStack getGas(final String name) {
        final Gas gas = GasRegistry.getGas(name);
        return (gas == null) ? null : new CraftTweakerGasStack(new GasStack(gas, 1));
    }
    
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        if (tokens.size() == 1 && tokens.get(0).getValue().equals("*")) {
            return this.symbolAny;
        }
        if (tokens.size() > 2 && tokens.get(0).getValue().equals("gas") && tokens.get(1).getValue().equals(":")) {
            return this.find(environment, tokens, 2, tokens.size());
        }
        return null;
    }
    
    private IZenSymbol find(final IEnvironmentGlobal environment, final List<Token> tokens, final int startIndex, final int endIndex) {
        final StringBuilder valueBuilder = new StringBuilder();
        for (int i = startIndex; i < endIndex; ++i) {
            final Token token = tokens.get(i);
            valueBuilder.append(token.getValue());
        }
        final Gas gas = GasRegistry.getGas(valueBuilder.toString());
        return (IZenSymbol)((gas == null) ? null : new GasReferenceSymbol(environment, valueBuilder.toString()));
    }
    
    private class GasReferenceSymbol implements IZenSymbol
    {
        private final IEnvironmentGlobal environment;
        private final String name;
        
        public GasReferenceSymbol(final IEnvironmentGlobal environment, final String name) {
            this.environment = environment;
            this.name = name;
        }
        
        public IPartialExpression instance(final ZenPosition zenPosition) {
            return (IPartialExpression)new ExpressionCallStatic(zenPosition, this.environment, GasBracketHandler.this.method, new Expression[] { (Expression)new ExpressionString(zenPosition, this.name) });
        }
    }
}
