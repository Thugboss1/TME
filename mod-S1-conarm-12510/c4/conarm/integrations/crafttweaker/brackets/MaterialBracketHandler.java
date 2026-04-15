// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.crafttweaker.brackets;

import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.item.IngredientAny;
import c4.conarm.integrations.crafttweaker.materials.ConArmMaterial;
import slimeknights.tconstruct.library.TinkerRegistry;
import c4.conarm.integrations.crafttweaker.materials.IConArmMaterial;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.symbols.IZenSymbol;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler(priority = 100)
@ZenRegister
public class MaterialBracketHandler implements IBracketHandler
{
    private final IZenSymbol symbolAny;
    private final IJavaMethod method;
    
    public static IConArmMaterial getMaterial(final String name) {
        return new ConArmMaterial(TinkerRegistry.getMaterial(name));
    }
    
    public MaterialBracketHandler() {
        this.symbolAny = CraftTweakerAPI.getJavaStaticFieldSymbol((Class)IngredientAny.class, "INSTANCE");
        this.method = CraftTweakerAPI.getJavaMethod((Class)MaterialBracketHandler.class, "getMaterial", new Class[] { String.class });
    }
    
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        if (tokens.size() == 1 && tokens.get(0).getValue().equals("*")) {
            return this.symbolAny;
        }
        if (tokens.size() > 2 && tokens.get(0).getValue().equals("conmat") && tokens.get(1).getValue().equals(":")) {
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
        final IConArmMaterial material = getMaterial(valueBuilder.toString());
        if (!material.getName().equals("unknown")) {
            CraftTweakerAPI.logInfo("Material wasn't null");
            return (IZenSymbol)new MaterialReferenceSymbol(environment, valueBuilder.toString());
        }
        CraftTweakerAPI.logInfo("Material was null");
        return null;
    }
    
    private class MaterialReferenceSymbol implements IZenSymbol
    {
        private final IEnvironmentGlobal environment;
        private final String name;
        
        MaterialReferenceSymbol(final IEnvironmentGlobal environment, final String name) {
            this.environment = environment;
            this.name = name;
        }
        
        public IPartialExpression instance(final ZenPosition position) {
            return (IPartialExpression)new ExpressionCallStatic(position, this.environment, MaterialBracketHandler.this.method, new Expression[] { (Expression)new ExpressionString(position, this.name) });
        }
    }
}
