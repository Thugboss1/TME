// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.expression.partial.IPartialExpression;
import org.objectweb.asm.Label;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionBool extends Expression
{
    private final boolean value;
    
    public ExpressionBool(final ZenPosition position, final boolean value) {
        super(position);
        this.value = value;
    }
    
    @Override
    public Expression cast(final ZenPosition position, final IEnvironmentGlobal environment, final ZenType type) {
        if (type == ZenType.BOOL) {
            return this;
        }
        return super.cast(position, environment, type);
    }
    
    @Override
    public Expression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        environment.error(position, "Bool constants do not have members");
        return new ExpressionInvalid(position, ZenType.BOOL);
    }
    
    @Override
    public ZenType getType() {
        return ZenType.BOOL;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (result) {
            if (this.value) {
                environment.getOutput().iConst1();
            }
            else {
                environment.getOutput().iConst0();
            }
        }
    }
    
    @Override
    public void compileIf(final Label onElse, final IEnvironmentMethod environment) {
        if (!this.value) {
            environment.getOutput().goTo(onElse);
        }
    }
}
