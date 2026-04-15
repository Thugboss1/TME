// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.tiles.base;

import net.minecraft.util.ITickable;

public abstract class TileEntityRestrictedTick extends TileColorableMachineComponent implements ITickable
{
    private long lastUpdateWorldTick;
    protected int ticksExisted;
    
    public TileEntityRestrictedTick() {
        this.lastUpdateWorldTick = -1L;
        this.ticksExisted = 0;
    }
    
    public final void func_73660_a() {
        final long currentTick = this.func_145831_w().func_82737_E();
        if (this.lastUpdateWorldTick == currentTick) {
            return;
        }
        this.lastUpdateWorldTick = currentTick;
        this.doRestrictedTick();
        ++this.ticksExisted;
    }
    
    public abstract void doRestrictedTick();
}
