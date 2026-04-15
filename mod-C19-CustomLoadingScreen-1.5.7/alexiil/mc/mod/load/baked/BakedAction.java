// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked;

import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public abstract class BakedAction extends BakedTickable
{
    protected final IExpressionNode.INodeBoolean conditionStart;
    protected final IExpressionNode.INodeBoolean conditionEnd;
    private boolean started;
    
    public BakedAction(final IExpressionNode.INodeBoolean conditionStart, final IExpressionNode.INodeBoolean conditionEnd) {
        this.started = false;
        this.conditionStart = conditionStart;
        this.conditionEnd = conditionEnd;
    }
    
    @Override
    public void tick(final MinecraftDisplayerRenderer renderer) {
        if (!this.started && this.conditionStart.evaluate()) {
            this.started = true;
            this.start();
        }
        else if (this.started) {
            this.tick();
        }
        if (this.started && this.conditionEnd.evaluate()) {
            this.started = false;
            this.end();
        }
    }
    
    protected abstract void start();
    
    protected abstract void tick();
    
    protected abstract void end();
}
