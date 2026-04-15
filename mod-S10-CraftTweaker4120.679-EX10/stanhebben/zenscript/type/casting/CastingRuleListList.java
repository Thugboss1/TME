// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenTypeArrayList;

public class CastingRuleListList implements ICastingRule
{
    private final ICastingRule base;
    private final ZenTypeArrayList from;
    private final ZenTypeArrayList to;
    
    public CastingRuleListList(final ICastingRule base, final ZenTypeArrayList from, final ZenTypeArrayList to) {
        this.base = base;
        this.from = from;
        this.to = to;
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
    
    @Override
    public ZenType getInputType() {
        return this.from;
    }
    
    @Override
    public ZenType getResultingType() {
        return this.to;
    }
}
