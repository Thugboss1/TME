// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.abstraction;

import net.minecraft.item.ItemStack;
import appeng.integration.IIntegrationModule;

public interface IRC extends IIntegrationModule
{
    default void rockCrusher(final ItemStack input, final ItemStack output) {
    }
    
    public static class Stub extends IIntegrationModule.Stub implements IRC
    {
    }
}
