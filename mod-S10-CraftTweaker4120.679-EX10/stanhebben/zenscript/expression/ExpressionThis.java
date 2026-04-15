// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class ExpressionThis extends Expression
{
    private final ZenType type;
    
    public ExpressionThis(final ZenPosition position, final ZenType type) {
        super(position);
        this.type = type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (result) {
            environment.getOutput().loadObject(0);
        }
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
}
