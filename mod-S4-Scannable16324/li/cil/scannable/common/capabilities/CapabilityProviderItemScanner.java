// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.capabilities;

import net.minecraftforge.energy.CapabilityEnergy;
import li.cil.scannable.common.config.Settings;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.item.ItemStack;
import li.cil.scannable.common.energy.EnergyStorageScanner;
import li.cil.scannable.common.inventory.ItemHandlerScanner;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public final class CapabilityProviderItemScanner implements ICapabilityProvider
{
    private final ItemHandlerScanner itemHandler;
    private final EnergyStorageScanner energyStorage;
    
    public CapabilityProviderItemScanner(final ItemStack container) {
        this.itemHandler = new ItemHandlerScanner(container);
        this.energyStorage = new EnergyStorageScanner(container);
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || (Settings.useEnergy() && capability == CapabilityEnergy.ENERGY);
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            this.itemHandler.updateFromNBT();
            return (T)this.itemHandler;
        }
        if (Settings.useEnergy() && capability == CapabilityEnergy.ENERGY) {
            this.energyStorage.updateFromNBT();
            return (T)this.energyStorage;
        }
        return null;
    }
}
