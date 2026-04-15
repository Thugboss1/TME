// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.util;

import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import vazkii.arl.interf.IDropInItem;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public abstract class AbstractDropIn implements ICapabilityProvider, IDropInItem
{
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return capability == AbstractDropIn.DROP_IN_CAPABILITY;
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        return (T)((capability == AbstractDropIn.DROP_IN_CAPABILITY) ? AbstractDropIn.DROP_IN_CAPABILITY.cast((Object)this) : null);
    }
}
