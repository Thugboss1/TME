// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.util.ArrayUtil;
import java.util.Collection;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.type.ZenTypeArrayList;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenTypeArray;

public class ExpressionArrayContains extends Expression
{
    private final ZenTypeArray type;
    private final Expression array;
    private final Expression toCheck;
    
    public ExpressionArrayContains(final ZenPosition position, final IEnvironmentGlobal environment, final Expression array, final Expression toCheck) {
        super(position);
        this.type = (ZenTypeArray)array.getType();
        this.array = array;
        this.toCheck = toCheck;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.array.compile(result, environment);
        this.toCheck.compile(result, environment);
        if (!result) {
            return;
        }
        if (this.type instanceof ZenTypeArrayList) {
            this.compileList(environment.getOutput());
        }
        else {
            this.compileArray(environment.getOutput());
        }
    }
    
    @Override
    public ZenType getType() {
        return ZenType.BOOL;
    }
    
    private final void compileList(final MethodOutput output) {
        output.invokeInterface(Collection.class, "contains", Boolean.TYPE, Object.class);
    }
    
    private final void compileArray(final MethodOutput output) {
        if (this.type.getBaseType().toJavaClass().isPrimitive()) {
            output.invokeStatic(ArrayUtil.class, "contains", Boolean.TYPE, this.type.toJavaClass(), this.type.getBaseType().toJavaClass());
        }
        else {
            output.invokeStatic(ArrayUtil.class, "contains", Boolean.TYPE, Object[].class, Object.class);
        }
    }
}
