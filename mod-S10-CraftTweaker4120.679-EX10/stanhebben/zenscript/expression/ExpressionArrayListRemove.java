// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.type.ZenType;
import java.util.Collection;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionArrayListRemove extends Expression
{
    private final Expression list;
    private final Expression val;
    
    public ExpressionArrayListRemove(final ZenPosition position, final Expression list, final Expression val) {
        super(position);
        this.list = list;
        this.val = val;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.list.compile(true, environment);
        this.val.cast(this.getPosition(), environment, ZenTypeUtil.checkPrimitive(this.val.getType())).compile(true, environment);
        environment.getOutput().invokeInterface(Collection.class, "remove", Boolean.TYPE, Object.class);
        if (!result) {
            environment.getOutput().pop();
        }
    }
    
    @Override
    public ZenType getType() {
        return ZenType.BOOL;
    }
}
