// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brackets;

import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.expression.ExpressionString;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.creativetabs.ICreativeTab;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.type.natives.IJavaMethod;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 100)
@ZenRegister
public class BracketHandlerCreativeTab implements IBracketHandler
{
    private final IJavaMethod method;
    
    public BracketHandlerCreativeTab() {
        this.method = CraftTweakerAPI.getJavaMethod(BracketHandlerCreativeTab.class, "getTabFromString", String.class);
    }
    
    public static ICreativeTab getTabFromString(final String name) {
        final ICreativeTab tab = CraftTweakerMC.creativeTabs.get(name);
        if (tab == null) {
            CraftTweakerAPI.logError("Couldn't find creative tab with name " + name);
        }
        return tab;
    }
    
    @Override
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        if (tokens.size() < 3) {
            return null;
        }
        if (!tokens.get(0).getValue().equalsIgnoreCase("creativetab") || !tokens.get(1).getValue().equals(":")) {
            return null;
        }
        return position -> {
            new ExpressionCallStatic(position, environment, this.method, new Expression[] { new ExpressionString(position, (String)tokens.subList(2, tokens.size()).stream().map(Token::getValue).collect(Collectors.joining())) });
            return;
        };
    }
    
    @Override
    public String getRegexMatchingString() {
        return "creativetab:.*";
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return ICreativeTab.class;
    }
}
