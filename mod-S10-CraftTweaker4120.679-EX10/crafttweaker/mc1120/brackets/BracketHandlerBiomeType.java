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
import java.util.Iterator;
import java.util.Collection;
import crafttweaker.mc1120.world.MCBiomeType;
import net.minecraftforge.common.BiomeDictionary;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.type.natives.IJavaMethod;
import crafttweaker.api.world.IBiomeType;
import java.util.Map;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 100)
@ZenRegister
public class BracketHandlerBiomeType implements IBracketHandler
{
    public static final Map<String, IBiomeType> biomeTypes;
    private final IJavaMethod method;
    
    public BracketHandlerBiomeType() {
        this.method = CraftTweakerAPI.getJavaMethod(BracketHandlerBiomeType.class, "getBiomeType", String.class);
    }
    
    public static void rebuildBiomeTypeRegistry() {
        BracketHandlerBiomeType.biomeTypes.clear();
        final Collection<BiomeDictionary.Type> types = BiomeDictionary.Type.getAll();
        for (final BiomeDictionary.Type t : types) {
            BracketHandlerBiomeType.biomeTypes.put(t.getName().toLowerCase(), new MCBiomeType(t));
        }
    }
    
    public static IBiomeType getBiomeType(final String name) {
        return BracketHandlerBiomeType.biomeTypes.get(name.toLowerCase());
    }
    
    @Override
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        if (tokens.size() > 2 && tokens.get(0).getValue().equals("biomeTypes") && tokens.get(1).getValue().equals(":")) {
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
        return "biomeTypes:.*";
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return IEntityDefinition.class;
    }
    
    static {
        biomeTypes = new HashMap<String, IBiomeType>();
    }
}
