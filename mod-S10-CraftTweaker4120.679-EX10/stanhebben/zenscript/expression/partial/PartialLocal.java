// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression.partial;

import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.ExpressionLocalSet;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.ExpressionLocalGet;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.symbols.SymbolLocal;
import stanhebben.zenscript.util.ZenPosition;

public class PartialLocal implements IPartialExpression
{
    private final ZenPosition position;
    private final SymbolLocal variable;
    
    public PartialLocal(final ZenPosition position, final SymbolLocal variable) {
        this.position = position;
        this.variable = variable;
    }
    
    @Override
    public Expression eval(final IEnvironmentGlobal environment) {
        return new ExpressionLocalGet(this.position, this.variable);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return this.variable.getType().getMember(position, environment, this, name);
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        if (this.variable.isFinal()) {
            environment.error(position, "value cannot be changed");
            return new ExpressionInvalid(position);
        }
        return new ExpressionLocalSet(position, this.variable, other);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
        return this.variable.getType().call(position, environment, this.eval(environment), values);
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return this.variable.getType().predictCallTypes(numArguments);
    }
    
    @Override
    public IZenSymbol toSymbol() {
        return this.variable;
    }
    
    @Override
    public ZenType getType() {
        return this.variable.getType();
    }
    
    @Override
    public ZenType toType(final IEnvironmentGlobal environment) {
        environment.error(this.position, "not a valid type");
        return ZenType.ANY;
    }
}
