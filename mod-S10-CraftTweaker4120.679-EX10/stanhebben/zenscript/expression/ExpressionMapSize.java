// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.util.ZenTypeUtil;
import java.util.Map;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenTypeInt;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;

public class ExpressionMapSize extends Expression
{
    private final Expression map;
    
    public ExpressionMapSize(final ZenPosition position, final Expression map) {
        super(position);
        this.map = map;
    }
    
    @Override
    public ZenType getType() {
        return ZenTypeInt.INSTANCE;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (result) {
            this.map.compile(true, environment);
            environment.getOutput().invokeInterface(ZenTypeUtil.internal(Map.class), "size", "()I");
        }
    }
}
