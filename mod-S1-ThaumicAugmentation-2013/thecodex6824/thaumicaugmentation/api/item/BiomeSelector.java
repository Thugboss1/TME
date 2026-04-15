// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.item;

import net.minecraft.nbt.NBTBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class BiomeSelector implements IBiomeSelector, INBTSerializable<NBTTagCompound>
{
    protected ResourceLocation id;
    
    public BiomeSelector() {
        this.id = IBiomeSelector.EMPTY;
    }
    
    public BiomeSelector(final ResourceLocation loc) {
        this.id = loc;
    }
    
    @Override
    public ResourceLocation getBiomeID() {
        return this.id;
    }
    
    @Override
    public void setBiomeID(final ResourceLocation loc) {
        this.id = loc;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.id = new ResourceLocation(nbt.func_74779_i("biome"));
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("biome", this.id.toString());
        return tag;
    }
}
