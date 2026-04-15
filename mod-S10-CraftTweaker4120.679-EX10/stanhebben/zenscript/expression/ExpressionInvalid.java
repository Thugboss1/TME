// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.expression.partial.IPartialExpression;
import org.objectweb.asm.Label;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenTypeAny;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class ExpressionInvalid extends Expression
{
    private final ZenType type;
    
    public ExpressionInvalid(final ZenPosition position) {
        super(position);
        this.type = ZenTypeAny.INSTANCE;
    }
    
    public ExpressionInvalid(final ZenPosition position, final ZenType type) {
        super(position);
        this.type = ((type == null) ? ZenType.ANY : type);
    }
    
    @Override
    public Expression getMember(final ZenPosition position, final IEnvironmentGlobal errors, final String name) {
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression cast(final ZenPosition position, final IEnvironmentGlobal errors, final ZenType type) {
        return new ExpressionInvalid(position, type);
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.type.defaultValue(this.getPosition()).compile(result, environment);
    }
    
    @Override
    public void compileIf(final Label onElse, final IEnvironmentMethod environment) {
        environment.getOutput().goTo(onElse);
    }
}
