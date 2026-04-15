// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.crafting;

import appeng.core.features.AEFeature;
import appeng.core.AEConfig;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import appeng.block.AEBaseItemBlock;

public class ItemCraftingStorage extends AEBaseItemBlock
{
    public ItemCraftingStorage(final Block id) {
        super(id);
    }
    
    public ItemStack getContainerItem(final ItemStack itemStack) {
        return AEApi.instance().definitions().blocks().craftingUnit().maybeStack(1).orElse(ItemStack.field_190927_a);
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return AEConfig.instance().isFeatureEnabled(AEFeature.ENABLE_DISASSEMBLY_CRAFTING);
    }
}
