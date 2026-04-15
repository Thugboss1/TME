// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.item;

import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class ImpetusLinker implements IImpetusLinker, INBTSerializable<NBTTagCompound>
{
    protected DimensionalBlockPos origin;
    
    public ImpetusLinker() {
        this.origin = DimensionalBlockPos.INVALID;
    }
    
    public ImpetusLinker(final DimensionalBlockPos startOrigin) {
        this.origin = startOrigin;
    }
    
    @Override
    public DimensionalBlockPos getOrigin() {
        return this.origin;
    }
    
    @Override
    public void setOrigin(final DimensionalBlockPos newOrigin) {
        this.origin = newOrigin;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        if (!this.origin.isInvalid()) {
            tag.func_74783_a("pos", this.origin.toArray());
        }
        return tag;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        if (nbt.func_150297_b("pos", 11)) {
            this.origin = new DimensionalBlockPos(nbt.func_74759_k("pos"));
        }
        else {
            this.origin = DimensionalBlockPos.INVALID;
        }
    }
}
