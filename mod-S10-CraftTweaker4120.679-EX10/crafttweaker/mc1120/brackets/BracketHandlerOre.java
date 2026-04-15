// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.brackets;

import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.compiler.ITypeRegistry;
import stanhebben.zenscript.type.natives.JavaMethod;
import crafttweaker.zenscript.GlobalRegistry;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.parser.Token;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import java.util.Iterator;
import crafttweaker.CraftTweakerAPI;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.List;
import crafttweaker.mc1120.oredict.MCOreDictEntry;
import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 100)
@ZenRegister
public class BracketHandlerOre implements IBracketHandler
{
    public static IOreDictEntry getOre(final String name) {
        return new MCOreDictEntry(name);
    }
    
    public static List<IOreDictEntry> getOreList(final String wildcardName) {
        final List<IOreDictEntry> result = new ArrayList<IOreDictEntry>();
        final Pattern wildcardPattern = Pattern.compile(wildcardName.replaceAll("\\*", ".+"));
        for (final IOreDictEntry someOreDict : CraftTweakerAPI.oreDict.getEntries()) {
            final String oreDictName = someOreDict.getName();
            if (wildcardPattern.matcher(oreDictName).matches()) {
                result.add(getOre(oreDictName));
            }
        }
        return result;
    }
    
    @Override
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        if (tokens.size() > 2 && tokens.get(0).getValue().equals("ore") && tokens.get(1).getValue().equals(":")) {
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
        final IJavaMethod method = JavaMethod.get(GlobalRegistry.getTypes(), BracketHandlerOre.class, valueBuilder.toString().contains("*") ? "getOreList" : "getOre", String.class);
        return position -> {
            new ExpressionCallStatic(position, environment, method, new Expression[] { new ExpressionString(position, valueBuilder.toString()) });
            return;
        };
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return IOreDictEntry.class;
    }
    
    @Override
    public String getRegexMatchingString() {
        return "ore:.*";
    }
}
