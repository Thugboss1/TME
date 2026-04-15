// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class ExpressionInstanceOf extends Expression
{
    private final Expression expression;
    private final ZenType type;
    
    public ExpressionInstanceOf(final ZenPosition position, final Expression expression, final ZenType type) {
        super(position);
        this.expression = expression;
        this.type = type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (!result) {
            return;
        }
        this.expression.compile(result, environment);
        environment.getOutput().instanceOf(ZenTypeUtil.internal(this.type.toJavaClass()));
    }
    
    @Override
    public ZenType getType() {
        return ZenType.BOOL;
    }
}
