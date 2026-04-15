// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.item;

import li.cil.scannable.common.capabilities.CapabilityProviderModuleEntity;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

abstract class AbstractItemScannerModuleEntity extends AbstractItemScannerModule
{
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)CapabilityProviderModuleEntity.INSTANCE;
    }
}
