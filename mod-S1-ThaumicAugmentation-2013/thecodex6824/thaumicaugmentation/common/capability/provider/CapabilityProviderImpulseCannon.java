// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.capability.provider;

import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusStorage;
import thecodex6824.thaumicaugmentation.api.augment.AugmentableItem;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

public class CapabilityProviderImpulseCannon implements ICapabilitySerializable<NBTTagCompound>
{
    private AugmentableItem augmentable;
    private ImpetusStorage energy;
    
    public CapabilityProviderImpulseCannon(final AugmentableItem aug, final ImpetusStorage e) {
        this.augmentable = aug;
        this.energy = e;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.augmentable.deserializeNBT(nbt.func_74775_l("augments"));
        this.energy.deserializeNBT(nbt.func_74775_l("energy"));
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74782_a("augments", (NBTBase)this.augmentable.serializeNBT());
        tag.func_74782_a("energy", (NBTBase)this.energy.serializeNBT());
        return tag;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityAugmentableItem.AUGMENTABLE_ITEM || capability == CapabilityImpetusStorage.IMPETUS_STORAGE;
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityAugmentableItem.AUGMENTABLE_ITEM) {
            return (T)CapabilityAugmentableItem.AUGMENTABLE_ITEM.cast((Object)this.augmentable);
        }
        if (capability == CapabilityImpetusStorage.IMPETUS_STORAGE) {
            return (T)CapabilityImpetusStorage.IMPETUS_STORAGE.cast((Object)this.energy);
        }
        return null;
    }
}
