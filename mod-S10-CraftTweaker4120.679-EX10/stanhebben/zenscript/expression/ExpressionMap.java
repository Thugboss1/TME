// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.util.MethodOutput;
import java.util.Map;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenTypeUtil;
import java.util.HashMap;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenTypeAssociative;

public class ExpressionMap extends Expression
{
    private final Expression[] keys;
    private final Expression[] values;
    private final ZenTypeAssociative type;
    
    public ExpressionMap(final ZenPosition position, final Expression[] keys, final Expression[] values, final ZenTypeAssociative type) {
        super(position);
        this.keys = keys;
        this.values = values;
        this.type = type;
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (result) {
            final ZenType keyType = this.type.getKeyType();
            final ZenType valueType = this.type.getValueType();
            final MethodOutput output = environment.getOutput();
            output.newObject(HashMap.class);
            output.dup();
            output.invokeSpecial(ZenTypeUtil.internal(HashMap.class), "<init>", "()V");
            for (int i = 0; i < this.keys.length; ++i) {
                output.dup();
                this.keys[i].cast(this.getPosition(), environment, keyType).compile(true, environment);
                this.values[i].cast(this.getPosition(), environment, valueType).compile(true, environment);
                output.invokeInterface(ZenTypeUtil.internal(Map.class), "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
                output.pop();
            }
        }
        else {
            for (final Expression key : this.keys) {
                key.compile(false, environment);
            }
            for (final Expression value : this.values) {
                value.compile(false, environment);
            }
        }
    }
    
    @Override
    public Expression cast(final ZenPosition position, final IEnvironmentGlobal environment, final ZenType type) {
        if (this.type.equals(type)) {
            return this;
        }
        if (type instanceof ZenTypeAssociative) {
            final ZenTypeAssociative associativeType = (ZenTypeAssociative)type;
            final Expression[] newKeys = new Expression[this.keys.length];
            final Expression[] newValues = new Expression[this.values.length];
            for (int i = 0; i < this.keys.length; ++i) {
                newKeys[i] = this.keys[i].cast(position, environment, associativeType.getKeyType());
                newValues[i] = this.values[i].cast(position, environment, associativeType.getValueType());
            }
            return new ExpressionMap(this.getPosition(), newKeys, newValues, associativeType);
        }
        final ICastingRule castingRule = this.type.getCastingRule(type, environment);
        if (castingRule == null) {
            environment.error(position, "cannot cast " + this.type + " to " + type);
            return new ExpressionInvalid(position, type);
        }
        return new ExpressionAs(position, this, castingRule);
    }
}
