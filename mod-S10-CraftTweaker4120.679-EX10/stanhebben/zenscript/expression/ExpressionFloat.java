// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.type.ZenTypeDoubleObject;
import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.type.ZenTypeFloatObject;
import stanhebben.zenscript.type.ZenTypeDouble;
import stanhebben.zenscript.type.ZenTypeFloat;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class ExpressionFloat extends Expression
{
    private final double value;
    private final ZenType type;
    
    public ExpressionFloat(final ZenPosition position, final double value, final ZenType type) {
        super(position);
        this.value = value;
        this.type = type;
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (!result) {
            return;
        }
        final MethodOutput output = environment.getOutput();
        if (this.type == ZenTypeFloat.INSTANCE) {
            output.constant((float)this.value);
        }
        else if (this.type == ZenTypeDouble.INSTANCE) {
            output.constant(this.value);
        }
        else if (this.type == ZenTypeFloatObject.INSTANCE) {
            output.constant((float)this.value);
            output.invokeStatic(ZenTypeUtil.internal(Float.class), "valueOf", "(F)Ljava/lang/Float;");
        }
        else {
            if (this.type != ZenTypeDoubleObject.INSTANCE) {
                throw new RuntimeException("Internal compiler error: source type is not a floating point type");
            }
            output.constant(this.value);
            output.invokeSpecial(ZenTypeUtil.internal(Double.class), "valueOf", "(D)Ljava/lang/Double;");
        }
    }
}
