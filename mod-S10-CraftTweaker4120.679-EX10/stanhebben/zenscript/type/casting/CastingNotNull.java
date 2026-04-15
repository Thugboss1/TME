// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.util.MethodOutput;
import org.objectweb.asm.Label;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;

public class CastingNotNull implements ICastingRule
{
    public ZenType fromType;
    
    public CastingNotNull(final ZenType fromType) {
        this.fromType = fromType;
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
        final MethodOutput output = method.getOutput();
        final Label labelElse = new Label();
        final Label labelAfter = new Label();
        output.ifNull(labelElse);
        output.iConst1();
        output.goTo(labelAfter);
        output.label(labelElse);
        output.iConst0();
        output.label(labelAfter);
    }
    
    @Override
    public ZenType getInputType() {
        return this.fromType;
    }
    
    @Override
    public ZenType getResultingType() {
        return ZenType.BOOL;
    }
}
