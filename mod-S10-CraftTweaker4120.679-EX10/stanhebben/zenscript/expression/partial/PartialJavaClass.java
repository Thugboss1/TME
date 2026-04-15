// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression.partial;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.symbols.SymbolJavaClass;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import java.lang.reflect.Type;
import stanhebben.zenscript.util.ZenPosition;

public class PartialJavaClass implements IPartialExpression
{
    private final ZenPosition position;
    private final Type cls;
    
    public PartialJavaClass(final ZenPosition position, final Type cls) {
        this.position = position;
        this.cls = cls;
    }
    
    @Override
    public Expression eval(final IEnvironmentGlobal environment) {
        environment.error(this.position, "cannot use class name as expression");
        return new ExpressionInvalid(this.position);
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        environment.error(position, "cannot assign to a class name");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return environment.getType(this.cls).getStaticMember(position, environment, name);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
        environment.error(position, "cannot call a class name");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public IZenSymbol toSymbol() {
        return new SymbolJavaClass(this.cls);
    }
    
    @Override
    public ZenType getType() {
        return null;
    }
    
    @Override
    public ZenType toType(final IEnvironmentGlobal environment) {
        return environment.getType(this.cls);
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return new ZenType[numArguments];
    }
}
