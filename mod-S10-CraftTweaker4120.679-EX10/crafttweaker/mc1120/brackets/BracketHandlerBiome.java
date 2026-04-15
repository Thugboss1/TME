// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brackets;

import java.util.HashMap;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import crafttweaker.api.entity.IEntityDefinition;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.type.natives.IJavaMethod;
import crafttweaker.api.world.IBiome;
import java.util.Map;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 100)
@ZenRegister
public class BracketHandlerBiome implements IBracketHandler
{
    private static final Map<String, IBiome> biomeNames;
    private final IJavaMethod method;
    
    public BracketHandlerBiome() {
        this.method = CraftTweakerAPI.getJavaMethod(BracketHandlerBiome.class, "getBiome", String.class);
    }
    
    public static void rebuildBiomeRegistry() {
        BracketHandlerBiome.biomeNames.clear();
        CraftTweakerAPI.game.getBiomes().forEach(iBiome -> {
            final IBiome biome = BracketHandlerBiome.biomeNames.put(iBiome.getId().split(":")[1], iBiome);
        });
    }
    
    public static IBiome getBiome(final String name) {
        return BracketHandlerBiome.biomeNames.get(name);
    }
    
    @Override
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        if (tokens.size() > 2 && tokens.get(0).getValue().equals("biome") && tokens.get(1).getValue().equals(":")) {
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
        return position -> {
            new ExpressionCallStatic(position, environment, this.method, new Expression[] { new ExpressionString(position, valueBuilder.toString()) });
            return;
        };
    }
    
    @Override
    public String getRegexMatchingString() {
        return "biome:.*";
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return IEntityDefinition.class;
    }
    
    static {
        biomeNames = new HashMap<String, IBiome>();
    }
}
