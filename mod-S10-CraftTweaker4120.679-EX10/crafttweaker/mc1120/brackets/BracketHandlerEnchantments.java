// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brackets;

import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import net.minecraft.util.ResourceLocation;
import crafttweaker.mc1120.enchantments.MCEnchantmentDefinition;
import net.minecraft.enchantment.Enchantment;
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
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.type.natives.IJavaMethod;
import crafttweaker.api.enchantments.IEnchantmentDefinition;
import java.util.HashMap;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 100)
@ZenRegister
public class BracketHandlerEnchantments implements IBracketHandler
{
    public static final HashMap<String, IEnchantmentDefinition> enchantments;
    private final IJavaMethod method;
    
    public BracketHandlerEnchantments() {
        updateEnchantmentRegistry();
        this.method = CraftTweakerAPI.getJavaMethod(BracketHandlerEnchantments.class, "getEnchantment", String.class);
    }
    
    public static IEnchantmentDefinition getEnchantment(final String id) {
        final IEnchantmentDefinition result = BracketHandlerEnchantments.enchantments.get(id);
        if (result == null) {
            CraftTweakerAPI.logError("Could not find Enchantment for the id " + id);
        }
        return result;
    }
    
    @Override
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        if (tokens.size() < 3) {
            return null;
        }
        if (!tokens.get(0).getValue().equalsIgnoreCase("enchantment") || !tokens.get(1).getValue().equals(":")) {
            return null;
        }
        return position -> {
            new ExpressionCallStatic(position, environment, this.method, new Expression[] { new ExpressionString(position, (String)tokens.subList(2, tokens.size()).stream().map(Token::getValue).collect(Collectors.joining())) });
            return;
        };
    }
    
    @Override
    public String getRegexMatchingString() {
        return "enchantment:.*";
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return IEnchantmentDefinition.class;
    }
    
    public static void updateEnchantmentRegistry() {
        Enchantment.field_185264_b.func_148742_b().forEach(key -> {
            final IEnchantmentDefinition enchantmentDefinition = BracketHandlerEnchantments.enchantments.computeIfAbsent(key.toString(), name -> new MCEnchantmentDefinition((Enchantment)Enchantment.field_185264_b.func_82594_a((Object)key)));
        });
    }
    
    static {
        enchantments = new HashMap<String, IEnchantmentDefinition>();
    }
}
