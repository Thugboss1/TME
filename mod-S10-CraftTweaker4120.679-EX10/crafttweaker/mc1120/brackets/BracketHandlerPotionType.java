// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brackets;

import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.potion.PotionType;
import crafttweaker.api.potions.IPotionType;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.type.natives.IJavaMethod;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 100)
@ZenRegister
public class BracketHandlerPotionType implements IBracketHandler
{
    private final IJavaMethod method;
    
    public BracketHandlerPotionType() {
        this.method = CraftTweakerAPI.getJavaMethod(BracketHandlerPotionType.class, "getFromString", String.class);
    }
    
    public static IPotionType getFromString(final String id) {
        final IPotionType result = CraftTweakerMC.getIPotionType(PotionType.func_185168_a(id));
        if (result == null) {
            CraftTweakerAPI.logError("Could not find PotionType for the id " + id);
        }
        return result;
    }
    
    @Override
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        if (tokens.size() > 2 && tokens.get(0).getValue().equalsIgnoreCase("potiontype") && tokens.get(1).getValue().equals(":")) {
            return this.find(environment, tokens, tokens.size());
        }
        return null;
    }
    
    private IZenSymbol find(final IEnvironmentGlobal environment, final List<Token> tokens, final int endIndex) {
        final StringBuilder valueBuilder = new StringBuilder();
        for (int i = 2; i < endIndex; ++i) {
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
        return "potiontype:.*";
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return IPotionType.class;
    }
}
