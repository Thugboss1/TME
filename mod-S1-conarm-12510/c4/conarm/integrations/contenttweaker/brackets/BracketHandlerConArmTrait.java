// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.contenttweaker.brackets;

import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.expression.ExpressionString;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.compiler.ITypeRegistry;
import stanhebben.zenscript.type.natives.JavaMethod;
import c4.conarm.integrations.contenttweaker.traits.ConArmTraitRepresentation;
import crafttweaker.zenscript.GlobalRegistry;
import stanhebben.zenscript.type.natives.IJavaMethod;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.BracketHandler;
import crafttweaker.zenscript.IBracketHandler;

@BracketHandler
@ZenRegister
@ModOnly("contenttweaker")
public class BracketHandlerConArmTrait implements IBracketHandler
{
    public final IJavaMethod method;
    
    public BracketHandlerConArmTrait() {
        this.method = JavaMethod.get((ITypeRegistry)GlobalRegistry.getTypes(), (Class)ConArmTraitRepresentation.class, "getFromString", new Class[] { String.class });
    }
    
    public IZenSymbol resolve(final IEnvironmentGlobal environment, final List<Token> tokens) {
        return (tokens != null && tokens.size() >= 3 && tokens.get(0).getValue().equalsIgnoreCase("conarmtrait")) ? (position -> new ExpressionCallStatic(position, environment, this.method, new Expression[] { (Expression)new ExpressionString(position, String.join("", (Iterable<? extends CharSequence>)tokens.subList(2, tokens.size()).stream().map(Token::getValue).collect(Collectors.toList())) + "_armor") })) : null;
    }
}
