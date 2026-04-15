// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import org.objectweb.asm.Label;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.expression.ExpressionNull;
import stanhebben.zenscript.util.ZenTypeUtil;
import org.objectweb.asm.Type;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.expression.ExpressionCallVirtual;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.compiler.ITypeRegistry;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.value.IntRange;
import stanhebben.zenscript.compiler.TypeRegistry;
import stanhebben.zenscript.type.natives.IJavaMethod;

public class ZenTypeIntRange extends ZenType
{
    public static final ZenTypeIntRange INSTANCE;
    private final IJavaMethod methodFrom;
    private final IJavaMethod methodTo;
    
    private ZenTypeIntRange() {
        final ITypeRegistry dummy = new TypeRegistry();
        this.methodFrom = JavaMethod.get(dummy, IntRange.class, "getFrom", new Class[0]);
        this.methodTo = JavaMethod.get(dummy, IntRange.class, "getTo", new Class[0]);
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal global) {
        throw new UnsupportedOperationException("range values cannot yet be used as any value");
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        environment.error(position, "cannot apply unary operators on int ranges");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        environment.error(position, "cannot apply binary operators on int ranges");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        environment.error(position, "cannot apply ternary operators on int ranges");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        environment.error(position, "cannot compare int ranges");
        return new ExpressionInvalid(position, ZenTypeIntRange.BOOL);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        switch (name) {
            case "from": {
                return new ExpressionCallVirtual(position, environment, this.methodFrom, value.eval(environment), new Expression[0]);
            }
            case "to": {
                return new ExpressionCallVirtual(position, environment, this.methodTo, value.eval(environment), new Expression[0]);
            }
            default: {
                environment.error(position, "no such member " + name + " in int range");
                return new ExpressionInvalid(position);
            }
        }
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        environment.error(position, "int ranges don't have static members");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        environment.error(position, "int ranges cannot be called");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        if (numValues == 1) {
            return new IntRangeIterator(methodOutput);
        }
        return null;
    }
    
    @Override
    public Class toJavaClass() {
        return IntRange.class;
    }
    
    @Override
    public Type toASMType() {
        return Type.getType((Class)IntRange.class);
    }
    
    @Override
    public int getNumberType() {
        return 0;
    }
    
    @Override
    public String getSignature() {
        return ZenTypeUtil.signature(IntRange.class);
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public String getName() {
        return "stanhebben.zenscript.value.IntRange";
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    static {
        INSTANCE = new ZenTypeIntRange();
    }
    
    private class IntRangeIterator implements IZenIterator
    {
        private final IEnvironmentMethod method;
        
        public IntRangeIterator(final IEnvironmentMethod methodOutput) {
            this.method = methodOutput;
        }
        
        @Override
        public void compileStart(final int[] locals) {
            final MethodOutput output = this.method.getOutput();
            output.dup();
            ZenTypeIntRange.this.methodFrom.invokeVirtual(output);
            output.storeInt(locals[0]);
            ZenTypeIntRange.this.methodTo.invokeVirtual(output);
        }
        
        @Override
        public void compilePreIterate(final int[] locals, final Label exit) {
        }
        
        @Override
        public void compilePostIterate(final int[] locals, final Label exit, final Label repeat) {
            final MethodOutput output = this.method.getOutput();
            output.dup();
            output.iinc(locals[0]);
            output.loadInt(locals[0]);
            output.ifICmpGT(repeat);
            output.goTo(exit);
        }
        
        @Override
        public void compileEnd() {
            this.method.getOutput().pop();
        }
        
        @Override
        public ZenType getType(final int i) {
            return ZenType.INT;
        }
    }
}
