// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment;

import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class Augment implements IAugment, INBTSerializable<NBTTagCompound>
{
    public void deserializeNBT(final NBTTagCompound nbt) {
    }
    
    public NBTTagCompound serializeNBT() {
        return new NBTTagCompound();
    }
    
    @Override
    public boolean isCompatible(final ItemStack otherAugment) {
        final IAugment other = (IAugment)otherAugment.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
        return other == null || other.getClass() != this.getClass();
    }
}
