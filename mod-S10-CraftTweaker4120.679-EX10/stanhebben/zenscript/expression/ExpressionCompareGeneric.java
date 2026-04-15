// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.util.MethodOutput;
import org.objectweb.asm.Label;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.annotations.CompareType;

public class ExpressionCompareGeneric extends Expression
{
    private final Expression value;
    private final CompareType type;
    
    public ExpressionCompareGeneric(final ZenPosition position, final Expression value, final CompareType type) {
        super(position);
        this.value = value;
        this.type = type;
    }
    
    @Override
    public ZenType getType() {
        return ZenType.BOOL;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.value.compile(result, environment);
        if (result) {
            final MethodOutput output = environment.getOutput();
            final Label lblThen = new Label();
            final Label lblEnd = new Label();
            switch (this.type) {
                case LT: {
                    output.ifLT(lblThen);
                    break;
                }
                case GT: {
                    output.ifGT(lblThen);
                    break;
                }
                case LE: {
                    output.ifLE(lblThen);
                    break;
                }
                case GE: {
                    output.ifGE(lblThen);
                    break;
                }
                case NE: {
                    output.ifNE(lblThen);
                    break;
                }
                case EQ: {
                    output.ifEQ(lblThen);
                    break;
                }
                default: {
                    throw new RuntimeException();
                }
            }
            output.iConst0();
            output.goTo(lblEnd);
            output.label(lblThen);
            output.iConst1();
            output.label(lblEnd);
        }
    }
}
