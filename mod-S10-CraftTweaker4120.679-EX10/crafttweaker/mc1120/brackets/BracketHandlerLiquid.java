// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brackets;

import java.util.HashMap;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import crafttweaker.mc1120.liquid.MCLiquidStack;
import net.minecraftforge.fluids.FluidStack;
import crafttweaker.api.liquid.ILiquidStack;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidRegistry;
import stanhebben.zenscript.compiler.ITypeRegistry;
import stanhebben.zenscript.type.natives.JavaMethod;
import crafttweaker.zenscript.GlobalRegistry;
import stanhebben.zenscript.type.natives.IJavaMethod;
import net.minecraftforge.fluids.Fluid;
import java.util.Map;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 100)
@ZenRegister
public class BracketHandlerLiquid implements IBracketHandler
{
    private static final Map<String, Fluid> fluidNames;
    private final IJavaMethod method;
    
    public BracketHandlerLiquid() {
        this.method = JavaMethod.get(GlobalRegistry.getTypes(), BracketHandlerLiquid.class, "getLiquid", String.class);
    }
    
    public static void rebuildLiquidRegistry() {
        BracketHandlerLiquid.fluidNames.clear();
        for (final String fluidName : FluidRegistry.getRegisteredFluids().keySet()) {
            BracketHandlerLiquid.fluidNames.put(fluidName.replace(" ", ""), FluidRegistry.getFluid(fluidName));
        }
    }
    
    public static ILiquidStack getLiquid(final String name) {
        final Fluid fluid = BracketHandlerLiquid.fluidNames.get(name);
        if (fluid != null) {
            return new MCLiquidStack(new FluidStack(fluid, 1));
        }
        return null;
    }
    
    @Override
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        if (tokens.size() > 2 && (tokens.get(0).getValue().equals("liquid") || tokens.get(0).getValue().equals("fluid")) && tokens.get(1).getValue().equals(":")) {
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
        final Fluid fluid = BracketHandlerLiquid.fluidNames.get(valueBuilder.toString());
        if (fluid != null) {
            return position -> {
                new ExpressionCallStatic(position, environment, this.method, new Expression[] { new ExpressionString(position, valueBuilder.toString()) });
                return;
            };
        }
        return null;
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return ILiquidStack.class;
    }
    
    @Override
    public String getRegexMatchingString() {
        return "(fluid|liquid):.*";
    }
    
    static {
        fluidNames = new HashMap<String, Fluid>();
    }
}
