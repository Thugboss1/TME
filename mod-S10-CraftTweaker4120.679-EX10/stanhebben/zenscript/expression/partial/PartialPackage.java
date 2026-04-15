// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression.partial;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.symbols.SymbolPackage;
import stanhebben.zenscript.util.ZenPosition;

public class PartialPackage implements IPartialExpression
{
    private final ZenPosition position;
    private final SymbolPackage contents;
    
    public PartialPackage(final ZenPosition position, final SymbolPackage contents) {
        this.position = position;
        this.contents = contents;
    }
    
    @Override
    public Expression eval(final IEnvironmentGlobal environment) {
        environment.error(this.position, "Cannot use package name as expression");
        return new ExpressionInvalid(this.position);
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        environment.error(position, "Cannot assign to a package");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        final IZenSymbol member = this.contents.get(name);
        if (member == null) {
            environment.error(position, "No such member: " + name);
            return new ExpressionInvalid(position);
        }
        return member.instance(position);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
        environment.error(position, "cannot call a package");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return new ZenType[numArguments];
    }
    
    @Override
    public IZenSymbol toSymbol() {
        return null;
    }
    
    @Override
    public ZenType getType() {
        return null;
    }
    
    @Override
    public ZenType toType(final IEnvironmentGlobal environment) {
        environment.error(this.position, "not a valid type");
        return ZenType.ANY;
    }
}
