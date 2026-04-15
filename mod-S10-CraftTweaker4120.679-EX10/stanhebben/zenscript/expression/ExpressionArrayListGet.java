// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenTypeUtil;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenTypeArrayList;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class ExpressionArrayListGet extends Expression
{
    private final Expression array;
    private final Expression index;
    private final ZenType type;
    private final ZenPosition position;
    
    public ExpressionArrayListGet(final ZenPosition position, final Expression array, final Expression index) {
        super(position);
        this.array = array;
        this.index = index;
        this.type = ((ZenTypeArrayList)array.getType()).getBaseType();
        this.position = position;
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (result) {
            this.array.compile(result, environment);
            this.index.compile(result, environment);
            environment.getOutput().invokeInterface(List.class, "get", Object.class, Integer.TYPE);
            environment.getOutput().checkCast(ZenTypeUtil.checkPrimitive(this.type).toASMType().getInternalName());
            if (ZenTypeUtil.isPrimitive(this.type)) {
                ZenTypeUtil.checkPrimitive(this.type).getCastingRule(this.type, environment).compile(environment);
            }
        }
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        return new ExpressionArrayListSet(position, this.array, this.index, other);
    }
}
