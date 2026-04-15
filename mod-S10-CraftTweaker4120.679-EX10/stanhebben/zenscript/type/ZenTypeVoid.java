// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import org.objectweb.asm.Type;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;

public class ZenTypeVoid extends ZenType
{
    public static final ZenTypeVoid INSTANCE;
    
    private ZenTypeVoid() {
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        environment.error(position, "void doesn't have members");
        return new ExpressionInvalid(position, this);
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        environment.error(position, "void doesn't have static members");
        return new ExpressionInvalid(position, this);
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return null;
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
    }
    
    @Override
    public Type toASMType() {
        return Type.VOID_TYPE;
    }
    
    @Override
    public int getNumberType() {
        return 0;
    }
    
    @Override
    public String getSignature() {
        return "V";
    }
    
    @Override
    public boolean isPointer() {
        return false;
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        environment.error(position, "void does not have operators");
        return new ExpressionInvalid(position, this);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        environment.error(position, "void does not have operators");
        return new ExpressionInvalid(position, this);
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        environment.error(position, "void does not have operators");
        return new ExpressionInvalid(position, this);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        environment.error(position, "void does not have operators");
        return new ExpressionInvalid(position, this);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        environment.error(position, "cannot call a void");
        return new ExpressionInvalid(position, this);
    }
    
    @Override
    public Class toJavaClass() {
        return Void.TYPE;
    }
    
    @Override
    public String getName() {
        return "void";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        throw new UnsupportedOperationException("Cannot convert void to anything, not even any");
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        throw new RuntimeException("void has no default value");
    }
    
    static {
        INSTANCE = new ZenTypeVoid();
    }
}
