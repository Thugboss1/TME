// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.type.ZenTypeEntry;
import stanhebben.zenscript.type.ZenTypeAssociative;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.util.ZenTypeUtil;
import java.util.Collection;
import java.util.Set;
import java.util.Map;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenTypeArrayBasic;

public class ExpressionMapEntrySet extends Expression
{
    private final Expression map;
    private final SetType setType;
    private final ZenTypeArrayBasic type;
    
    public ExpressionMapEntrySet(final ZenPosition position, final Expression map, final String whichSet) {
        super(position);
        this.map = map;
        if (whichSet.contains("value")) {
            this.setType = SetType.VALUES;
        }
        else if (whichSet.contains("key")) {
            this.setType = SetType.KEYS;
        }
        else {
            this.setType = SetType.ENTRIES;
        }
        this.type = this.makeType(map);
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.map.compile(result, environment);
        final MethodOutput output = environment.getOutput();
        switch (this.setType) {
            case KEYS: {
                output.invokeInterface(Map.class, "keySet", Set.class, new Class[0]);
                break;
            }
            case VALUES: {
                output.invokeInterface(Map.class, "values", Collection.class, new Class[0]);
                break;
            }
            case ENTRIES: {
                output.invokeInterface(Map.class, "entrySet", Set.class, new Class[0]);
                break;
            }
        }
        output.iConst0();
        output.newArray(this.type.getBaseType().toASMType());
        output.invokeInterface(Collection.class, "toArray", Object[].class, Object[].class);
        output.checkCast(ZenTypeUtil.internal(this.getType().toJavaClass()));
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
    
    private ZenTypeArrayBasic makeType(final Expression map) {
        final ZenTypeAssociative mapType = (ZenTypeAssociative)map.getType();
        switch (this.setType) {
            case KEYS: {
                return new ZenTypeArrayBasic(mapType.getKeyType());
            }
            case VALUES: {
                return new ZenTypeArrayBasic(mapType.getValueType());
            }
            default: {
                return new ZenTypeArrayBasic(new ZenTypeEntry(mapType));
            }
        }
    }
    
    private enum SetType
    {
        VALUES, 
        KEYS, 
        ENTRIES;
    }
}
