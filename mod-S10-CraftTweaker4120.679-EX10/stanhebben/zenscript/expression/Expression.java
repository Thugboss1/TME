// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.symbols.IZenSymbol;
import org.objectweb.asm.Label;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.type.casting.CastingAnySubtype;
import java.util.Objects;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.parser.expression.ParsedExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.ZenTokener;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.expression.partial.IPartialExpression;

public abstract class Expression implements IPartialExpression
{
    private final ZenPosition position;
    
    public Expression(final ZenPosition position) {
        this.position = position;
    }
    
    public static Expression parse(final ZenTokener parser, final IEnvironmentMethod environment, final ZenType predictedType) {
        return ParsedExpression.read(parser, environment).compile(environment, predictedType).eval(environment);
    }
    
    public ZenPosition getPosition() {
        return this.position;
    }
    
    public Expression cast(final ZenPosition position, final IEnvironmentGlobal environment, final ZenType type) {
        if (this.getType().equals(type)) {
            return this;
        }
        if (Objects.equals(type.toJavaClass(), Object.class)) {
            if (!this.getType().toJavaClass().isPrimitive()) {
                return this;
            }
            final Class clazz = this.getType().toJavaClass();
            ICastingRule castingRule = null;
            if (clazz.equals(Integer.TYPE)) {
                castingRule = this.getType().getCastingRule(ZenType.INTOBJECT, environment);
            }
            else if (clazz.equals(Double.TYPE)) {
                castingRule = this.getType().getCastingRule(ZenType.DOUBLEOBJECT, environment);
            }
            else if (clazz.equals(Boolean.TYPE)) {
                castingRule = this.getType().getCastingRule(ZenType.BOOLOBJECT, environment);
            }
            else if (clazz.equals(Short.TYPE)) {
                castingRule = this.getType().getCastingRule(ZenType.SHORTOBJECT, environment);
            }
            else if (clazz.equals(Float.TYPE)) {
                castingRule = this.getType().getCastingRule(ZenType.FLOATOBJECT, environment);
            }
            else if (clazz.equals(Byte.TYPE)) {
                castingRule = this.getType().getCastingRule(ZenType.BYTEOBJECT, environment);
            }
            else if (clazz.equals(Long.TYPE)) {
                castingRule = this.getType().getCastingRule(ZenType.LONGOBJECT, environment);
            }
            if (castingRule != null) {
                return new ExpressionAs(position, this, castingRule);
            }
            environment.error(position, "Cannot cast primitive " + this.getType() + " to " + type);
            return new ExpressionInvalid(position, type);
        }
        else {
            final ICastingRule castingRule2 = this.getType().getCastingRule(type, environment);
            if (castingRule2 != null) {
                return new ExpressionAs(position, this, castingRule2);
            }
            if (this.getType().canCastImplicit(type, environment)) {
                return new ExpressionAs(position, this, new CastingAnySubtype(this.getType(), type));
            }
            environment.error(position, "Cannot cast " + this.getType() + " to " + type);
            return new ExpressionInvalid(position, type);
        }
    }
    
    public abstract void compile(final boolean p0, final IEnvironmentMethod p1);
    
    public void compileIf(final Label onElse, final IEnvironmentMethod environment) {
        if (this.getType() == ZenType.BOOL) {
            this.compile(true, environment);
            environment.getOutput().ifEQ(onElse);
        }
        else {
            if (!this.getType().isPointer()) {
                throw new RuntimeException("cannot compile non-pointer non-boolean value to if condition");
            }
            this.compile(true, environment);
            environment.getOutput().ifNull(onElse);
        }
    }
    
    @Override
    public Expression eval(final IEnvironmentGlobal environment) {
        return this;
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        environment.error(position, "not a valid lvalue");
        return new ExpressionInvalid(position, this.getType());
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return this.getType().getMember(position, environment, this, name);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
        return this.getType().call(position, environment, this, values);
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return this.getType().predictCallTypes(numArguments);
    }
    
    @Override
    public IZenSymbol toSymbol() {
        return null;
    }
    
    @Override
    public ZenType toType(final IEnvironmentGlobal environment) {
        environment.error(this.position, "not a valid type");
        return ZenType.ANY;
    }
}
