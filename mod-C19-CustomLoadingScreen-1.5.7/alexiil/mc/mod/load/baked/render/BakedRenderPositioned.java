// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.render;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;
import alexiil.mc.mod.load.baked.BakedRender;

public abstract class BakedRenderPositioned extends BakedRender
{
    protected final NodeVariableDouble varWidth;
    protected final NodeVariableDouble varHeight;
    
    public BakedRenderPositioned(final NodeVariableDouble varWidth, final NodeVariableDouble varHeight) {
        this.varWidth = varWidth;
        this.varHeight = varHeight;
    }
}
