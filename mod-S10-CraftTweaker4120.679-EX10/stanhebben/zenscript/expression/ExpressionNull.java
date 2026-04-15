// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import org.objectweb.asm.Label;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenTypeNull;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionNull extends Expression
{
    public ExpressionNull(final ZenPosition position) {
        super(position);
    }
    
    @Override
    public Expression cast(final ZenPosition position, final IEnvironmentGlobal environment, final ZenType type) {
        if (type.isPointer()) {
            return this;
        }
        environment.error(position, "Cannot convert null to " + type);
        return new ExpressionInvalid(position);
    }
    
    @Override
    public ZenType getType() {
        return ZenTypeNull.INSTANCE;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (result) {
            environment.getOutput().aConstNull();
        }
    }
    
    @Override
    public void compileIf(final Label onElse, final IEnvironmentMethod environment) {
        environment.getOutput().goTo(onElse);
    }
}
