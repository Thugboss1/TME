// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.util.ZenTypeUtil;
import java.util.Map;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenTypeAssociative;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenTypeVoid;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class ExpressionMapIndexSet extends Expression
{
    private final Expression map;
    private final Expression index;
    private final Expression value;
    private final ZenType type;
    
    public ExpressionMapIndexSet(final ZenPosition position, final Expression map, final Expression index, final Expression value) {
        super(position);
        this.map = map;
        this.index = index;
        this.value = value;
        this.type = ZenTypeVoid.INSTANCE;
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (result) {
            this.map.compile(result, environment);
            this.index.cast(this.getPosition(), environment, ((ZenTypeAssociative)this.map.getType()).getKeyType()).compile(result, environment);
            this.value.cast(this.getPosition(), environment, ((ZenTypeAssociative)this.map.getType()).getValueType()).compile(result, environment);
            environment.getOutput().invokeInterface(ZenTypeUtil.internal(Map.class), "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
            environment.getOutput().pop();
        }
    }
}
