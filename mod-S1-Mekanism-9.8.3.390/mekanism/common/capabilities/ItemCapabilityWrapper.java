// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public class ItemCapabilityWrapper implements ICapabilityProvider
{
    protected final ItemStack itemStack;
    private List<ItemCapability> capabilities;
    
    public ItemCapabilityWrapper(final ItemStack stack, final ItemCapability... caps) {
        this.capabilities = new ArrayList<ItemCapability>();
        this.itemStack = stack;
        for (final ItemCapability c : caps) {
            c.wrapper = this;
            this.capabilities.add(c);
        }
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        for (final ItemCapability cap : this.capabilities) {
            if (cap.canProcess(capability)) {
                return true;
            }
        }
        return false;
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        for (final ItemCapability cap : this.capabilities) {
            if (cap.canProcess(capability)) {
                return (T)cap;
            }
        }
        return null;
    }
    
    public abstract static class ItemCapability
    {
        private ItemCapabilityWrapper wrapper;
        
        public abstract boolean canProcess(final Capability<?> p0);
        
        public ItemStack getStack() {
            return this.wrapper.itemStack;
        }
    }
}
