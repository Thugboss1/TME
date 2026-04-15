// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.abstraction;

import net.minecraft.item.ItemStack;
import appeng.integration.IIntegrationModule;

public interface IInvTweaks extends IIntegrationModule
{
    default int compareItems(final ItemStack i, final ItemStack j) {
        throw new UnsupportedOperationException();
    }
    
    public static class Stub extends IIntegrationModule.Stub implements IInvTweaks
    {
    }
}
