// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.abstraction;

import net.minecraft.item.ItemStack;
import appeng.integration.IIntegrationModule;

public interface IMekanism extends IIntegrationModule
{
    default void addCrusherRecipe(final ItemStack in, final ItemStack out) {
    }
    
    default void addEnrichmentChamberRecipe(final ItemStack in, final ItemStack out) {
    }
    
    public static class Stub extends IIntegrationModule.Stub implements IMekanism
    {
    }
}
