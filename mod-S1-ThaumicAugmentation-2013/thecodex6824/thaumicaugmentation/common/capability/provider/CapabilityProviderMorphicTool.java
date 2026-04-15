// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.capability.provider;

import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.api.item.CapabilityMorphicTool;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.common.capability.MorphicTool;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

public class CapabilityProviderMorphicTool implements ICapabilitySerializable<NBTTagCompound>
{
    private MorphicTool morphic;
    
    public CapabilityProviderMorphicTool(final MorphicTool tool) {
        this.morphic = tool;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityMorphicTool.MORPHIC_TOOL || this.morphic.getFunctionalStack().hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityMorphicTool.MORPHIC_TOOL) {
            return (T)CapabilityMorphicTool.MORPHIC_TOOL.cast((Object)this.morphic);
        }
        return (T)this.morphic.getFunctionalStack().getCapability((Capability)capability, facing);
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.morphic.deserializeNBT(nbt);
    }
    
    public NBTTagCompound serializeNBT() {
        return this.morphic.serializeNBT();
    }
}
