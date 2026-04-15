// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class ExpressionArgument extends Expression
{
    private final int id;
    private final ZenType type;
    
    public ExpressionArgument(final ZenPosition position, final int id, final ZenType type) {
        super(position);
        this.id = id;
        this.type = type;
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        environment.getOutput().load(this.type.toASMType(), this.id);
    }
}
