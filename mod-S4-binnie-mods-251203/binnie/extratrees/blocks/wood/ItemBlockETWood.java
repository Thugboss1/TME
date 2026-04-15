// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.wood;

import forestry.api.arboriculture.IWoodType;
import binnie.extratrees.wood.WoodManager;
import net.minecraft.item.ItemStack;
import forestry.arboriculture.items.ItemBlockWood;
import forestry.arboriculture.IWoodTyped;
import net.minecraft.block.Block;

public class ItemBlockETWood<V extends Block & IWoodTyped> extends ItemBlockWood<V>
{
    public ItemBlockETWood(final V block) {
        super((Block)block);
        this.setRegistryName(block.getRegistryName());
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        final IWoodTyped wood = (IWoodTyped)this.func_179223_d();
        final int meta = itemstack.func_77960_j();
        final IWoodType woodType = wood.getWoodType(meta);
        return WoodManager.getDisplayName(wood, woodType);
    }
}
