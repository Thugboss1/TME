// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.capabilities;

import li.cil.scannable.client.scanning.ScanResultProviderStructure;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public enum CapabilityProviderModuleStructure implements ICapabilityProvider
{
    INSTANCE;
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityScanResultProvider.SCAN_RESULT_PROVIDER_CAPABILITY;
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityScanResultProvider.SCAN_RESULT_PROVIDER_CAPABILITY) {
            return (T)ScanResultProviderStructure.INSTANCE;
        }
        return null;
    }
}
