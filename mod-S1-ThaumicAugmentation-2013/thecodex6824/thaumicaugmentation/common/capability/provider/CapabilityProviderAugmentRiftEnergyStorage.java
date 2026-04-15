// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.capability.provider;

import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusStorage;
import thecodex6824.thaumicaugmentation.api.augment.Augment;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

public class CapabilityProviderAugmentRiftEnergyStorage implements ICapabilitySerializable<NBTTagCompound>
{
    private Augment augment;
    private ImpetusStorage energy;
    
    public CapabilityProviderAugmentRiftEnergyStorage(final Augment aug, final ImpetusStorage e) {
        this.augment = aug;
        this.energy = e;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.augment.deserializeNBT(nbt.func_74775_l("augment"));
        this.energy.deserializeNBT(nbt.func_74775_l("energy"));
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74782_a("augment", (NBTBase)this.augment.serializeNBT());
        tag.func_74782_a("energy", (NBTBase)this.energy.serializeNBT());
        return tag;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityAugment.AUGMENT || capability == CapabilityImpetusStorage.IMPETUS_STORAGE;
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityAugment.AUGMENT) {
            return (T)CapabilityAugment.AUGMENT.cast((Object)this.augment);
        }
        if (capability == CapabilityImpetusStorage.IMPETUS_STORAGE) {
            return (T)CapabilityImpetusStorage.IMPETUS_STORAGE.cast((Object)this.energy);
        }
        return null;
    }
}
