// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenTypeUtil;
import java.util.Map;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenTypeEntry;

public class ExpressionEntryGet extends Expression
{
    private final Expression entry;
    private final ZenTypeEntry type;
    private final boolean isKey;
    
    public ExpressionEntryGet(final ZenPosition position, final Expression entry, final boolean isKey) {
        super(position);
        this.entry = entry;
        this.type = (ZenTypeEntry)entry.getType();
        this.isKey = isKey;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.entry.compile(result, environment);
        environment.getOutput().invokeInterface(Map.Entry.class, this.isKey ? "getKey" : "getValue", Object.class, new Class[0]);
        environment.getOutput().checkCast(ZenTypeUtil.internal(this.getType().toJavaClass()));
    }
    
    @Override
    public ZenType getType() {
        return this.isKey ? this.type.getKeyType() : this.type.getValueType();
    }
}
