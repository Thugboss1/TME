// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.util.ZenTypeUtil;
import java.util.Map;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenTypeAssociative;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionMapContains extends Expression
{
    private final Expression map;
    private final Expression key;
    
    public ExpressionMapContains(final ZenPosition position, final Expression map, final Expression key) {
        super(position);
        this.map = map;
        this.key = key;
    }
    
    @Override
    public ZenType getType() {
        return ZenType.BOOL;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (result) {
            final ZenTypeAssociative mapType = (ZenTypeAssociative)this.map.getType();
            this.map.compile(result, environment);
            this.key.cast(this.getPosition(), environment, mapType.getKeyType()).compile(result, environment);
            environment.getOutput().invokeInterface(ZenTypeUtil.internal(Map.class), "containsKey", "(Ljava/lang/Object;)Z");
        }
    }
}
