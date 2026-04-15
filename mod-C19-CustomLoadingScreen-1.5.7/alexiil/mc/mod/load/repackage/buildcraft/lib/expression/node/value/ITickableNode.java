// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public interface ITickableNode
{
    void refresh();
    
    void tick();
    
    public interface Source
    {
        ITickableNode createTickable();
        
        void setSource(final IExpressionNode p0);
    }
}
