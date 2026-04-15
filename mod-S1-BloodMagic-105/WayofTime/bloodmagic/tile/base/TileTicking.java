// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile.base;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ITickable;

public abstract class TileTicking extends TileBase implements ITickable
{
    private int ticksExisted;
    private boolean shouldTick;
    
    public TileTicking() {
        this.shouldTick = true;
    }
    
    public final void func_73660_a() {
        if (this.shouldTick()) {
            ++this.ticksExisted;
            this.onUpdate();
        }
    }
    
    @Override
    void deserializeBase(final NBTTagCompound tagCompound) {
        this.ticksExisted = tagCompound.func_74762_e("ticksExisted");
        this.shouldTick = tagCompound.func_74767_n("shouldTick");
    }
    
    @Override
    NBTTagCompound serializeBase(final NBTTagCompound tagCompound) {
        tagCompound.func_74768_a("ticksExisted", this.getTicksExisted());
        tagCompound.func_74757_a("shouldTick", this.shouldTick());
        return tagCompound;
    }
    
    public abstract void onUpdate();
    
    public int getTicksExisted() {
        return this.ticksExisted;
    }
    
    public void resetLifetime() {
        this.ticksExisted = 0;
    }
    
    public boolean shouldTick() {
        return this.shouldTick;
    }
    
    public void setShouldTick(final boolean shouldTick) {
        this.shouldTick = shouldTick;
    }
}
