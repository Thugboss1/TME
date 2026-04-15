// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.type.ZenTypeDouble;
import stanhebben.zenscript.type.ZenTypeFloat;
import stanhebben.zenscript.type.ZenTypeLong;
import stanhebben.zenscript.type.ZenTypeInt;
import stanhebben.zenscript.type.ZenTypeShort;
import stanhebben.zenscript.type.ZenTypeByte;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.annotations.OperatorType;

public class ExpressionArithmeticUnary extends Expression
{
    private final Expression base;
    private final OperatorType operator;
    
    public ExpressionArithmeticUnary(final ZenPosition position, final OperatorType operator, final Expression base) {
        super(position);
        this.base = base;
        this.operator = operator;
    }
    
    @Override
    public ZenType getType() {
        return this.base.getType();
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.base.compile(result, environment);
        final MethodOutput output = environment.getOutput();
        if (result) {
            final ZenType type = this.base.getType();
            if (type == ZenType.BOOL) {
                if (this.operator == OperatorType.NOT) {
                    output.iXorVs1();
                    return;
                }
            }
            else if (type == ZenTypeByte.INSTANCE || type == ZenTypeShort.INSTANCE || type == ZenTypeInt.INSTANCE) {
                if (this.operator == OperatorType.NOT) {
                    output.iNot();
                    return;
                }
                if (this.operator == OperatorType.NEG) {
                    output.iNeg();
                    return;
                }
            }
            else if (type == ZenTypeLong.INSTANCE) {
                if (this.operator == OperatorType.NOT) {
                    output.lNot();
                    return;
                }
                if (this.operator == OperatorType.NEG) {
                    output.lNeg();
                    return;
                }
            }
            else if (type == ZenTypeFloat.INSTANCE) {
                if (this.operator == OperatorType.NEG) {
                    output.fNeg();
                    return;
                }
            }
            else if (type == ZenTypeDouble.INSTANCE && this.operator == OperatorType.NEG) {
                output.dNeg();
                return;
            }
        }
        environment.error(this.getPosition(), "Invalid operation");
    }
}
