// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brackets;

import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import java.util.HashMap;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import crafttweaker.mc1120.potions.MCPotion;
import crafttweaker.api.potions.IPotion;
import java.util.Iterator;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.type.natives.IJavaMethod;
import net.minecraft.potion.Potion;
import java.util.Map;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 100)
@ZenRegister
public class BracketHandlerPotion implements IBracketHandler
{
    private static final Map<String, Potion> potionNames;
    private final IJavaMethod method;
    
    public BracketHandlerPotion() {
        this.method = CraftTweakerAPI.getJavaMethod(BracketHandlerPotion.class, "getPotion", String.class);
    }
    
    public static Map<String, Potion> getPotionNames() {
        return BracketHandlerPotion.potionNames;
    }
    
    public static void rebuildRegistry() {
        BracketHandlerPotion.potionNames.clear();
        for (final Potion potion : ForgeRegistries.POTIONS) {
            BracketHandlerPotion.potionNames.put(potion.getRegistryName().toString(), potion);
        }
    }
    
    public static IPotion getPotion(final String name) {
        final Potion pot = BracketHandlerPotion.potionNames.get(name);
        if (pot == null) {
            return null;
        }
        return new MCPotion(pot);
    }
    
    @Override
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        return (tokens.size() > 2 && tokens.get(0).getValue().equals("potion") && tokens.get(1).getValue().equals(":")) ? this.find(environment, tokens, 2, tokens.size()) : null;
    }
    
    private IZenSymbol find(final IEnvironmentGlobal environment, final List<Token> tokens, final int startIndex, final int endIndex) {
        final StringBuilder valueBuilder = new StringBuilder();
        for (int i = startIndex; i < endIndex; ++i) {
            final Token token = tokens.get(i);
            valueBuilder.append(token.getValue());
        }
        return new PotionReferenceSymbol(environment, valueBuilder.toString());
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return IPotion.class;
    }
    
    @Override
    public String getRegexMatchingString() {
        return "potion:.*";
    }
    
    static {
        potionNames = new HashMap<String, Potion>();
    }
    
    private class PotionReferenceSymbol implements IZenSymbol
    {
        private final IEnvironmentGlobal environment;
        private final String name;
        
        public PotionReferenceSymbol(final IEnvironmentGlobal environment, final String name) {
            this.environment = environment;
            this.name = name;
        }
        
        @Override
        public IPartialExpression instance(final ZenPosition position) {
            return new ExpressionCallStatic(position, this.environment, BracketHandlerPotion.this.method, new Expression[] { new ExpressionString(position, this.name) });
        }
    }
}
