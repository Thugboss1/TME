// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.tile;

import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.api.util.FluxRiftReconstructor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class RiftJar implements IRiftJar, INBTSerializable<NBTTagCompound>
{
    protected FluxRiftReconstructor rift;
    
    public RiftJar() {
        this.rift = new FluxRiftReconstructor(0, 0);
    }
    
    public RiftJar(final int seed, final int size) {
        this.rift = new FluxRiftReconstructor(seed, size);
    }
    
    @Override
    public boolean hasRift() {
        return this.rift.getRiftSize() > 0;
    }
    
    @Override
    public FluxRiftReconstructor getRift() {
        return this.rift;
    }
    
    @Override
    public void setRift(final FluxRiftReconstructor newRift) {
        this.rift = newRift;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("seed", this.rift.getRiftSeed());
        tag.func_74768_a("size", this.rift.getRiftSize());
        return tag;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.rift = new FluxRiftReconstructor(nbt.func_74762_e("seed"), nbt.func_74762_e("size"));
    }
}
