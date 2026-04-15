// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.capability.provider;

import net.minecraft.nbt.NBTBase;
import baubles.api.cap.BaublesCapabilities;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import baubles.api.cap.BaubleItem;
import thecodex6824.thaumicaugmentation.api.augment.AugmentableItem;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

public class CapabilityProviderHarness implements ICapabilitySerializable<NBTTagCompound>
{
    private AugmentableItem augmentable;
    private BaubleItem bauble;
    
    public CapabilityProviderHarness(final AugmentableItem a, final BaubleItem b) {
        this.augmentable = a;
        this.bauble = b;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityAugmentableItem.AUGMENTABLE_ITEM || capability == BaublesCapabilities.CAPABILITY_ITEM_BAUBLE;
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityAugmentableItem.AUGMENTABLE_ITEM) {
            return (T)CapabilityAugmentableItem.AUGMENTABLE_ITEM.cast((Object)this.augmentable);
        }
        if (capability == BaublesCapabilities.CAPABILITY_ITEM_BAUBLE) {
            return (T)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE.cast((Object)this.bauble);
        }
        return null;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.augmentable.deserializeNBT(nbt);
    }
    
    public NBTTagCompound serializeNBT() {
        return this.augmentable.serializeNBT();
    }
}
