// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brackets;

import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import crafttweaker.api.damage.IDamageSource;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.ITypeRegistry;
import stanhebben.zenscript.type.natives.JavaMethod;
import crafttweaker.mc1120.damage.expand.MCDamageSourceExpand;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.type.natives.IJavaMethod;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 10)
@ZenRegister
public class BracketHandlerDamageSource implements IBracketHandler
{
    private final IJavaMethod method;
    
    public BracketHandlerDamageSource() {
        this.method = CraftTweakerAPI.getJavaMethod(BracketHandlerDamageSource.class, "getFromString", String.class);
    }
    
    @Override
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        if (tokens == null || tokens.size() < 3 || !tokens.get(0).getValue().equalsIgnoreCase("damageSource")) {
            return null;
        }
        final String value;
        final String name = value = tokens.get(2).getValue();
        switch (value) {
            case "IN_FIRE":
            case "LIGHTNING_BOLT":
            case "ON_FIRE":
            case "LAVA":
            case "HOT_FLOOR":
            case "IN_WALL":
            case "CRAMMING":
            case "DROWN":
            case "STARVE":
            case "CACTUS":
            case "FALL":
            case "FLY_INTO_WALL":
            case "OUT_OF_WORLD":
            case "GENERIC":
            case "MAGIC":
            case "WITHER":
            case "ANVIL":
            case "FALLING_BLOCK":
            case "DRAGON_BREATH":
            case "FIREWORKS": {
                return this.makeSymbolSwitched(name, environment);
            }
            default: {
                return this.makeSymbol(name, environment);
            }
        }
    }
    
    private IZenSymbol makeSymbolSwitched(final String name, final IEnvironmentGlobal environment) {
        return position -> new ExpressionCallStatic(position, environment, JavaMethod.get(environment.getEnvironment().getTypeRegistry(), MCDamageSourceExpand.class, name, new Class[0]), new Expression[0]);
    }
    
    private IZenSymbol makeSymbol(final String name, final IEnvironmentGlobal environment) {
        return position -> {
            new ExpressionCallStatic(position, environment, this.method, new Expression[] { new ExpressionString(position, name) });
            return;
        };
    }
    
    public static IDamageSource getFromString(final String name) {
        return MCDamageSourceExpand.createOfType(name);
    }
    
    @Override
    public String getRegexMatchingString() {
        return "damageSource:.*";
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return IDamageSource.class;
    }
}
