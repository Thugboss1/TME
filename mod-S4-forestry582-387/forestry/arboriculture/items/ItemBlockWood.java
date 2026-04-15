// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.items;

import forestry.api.arboriculture.IWoodType;
import forestry.arboriculture.WoodHelper;
import net.minecraft.item.ItemStack;
import forestry.core.items.ItemBlockForestry;
import forestry.arboriculture.IWoodTyped;
import net.minecraft.block.Block;

public class ItemBlockWood<B extends Block & IWoodTyped> extends ItemBlockForestry<B>
{
    public ItemBlockWood(final B block) {
        super(block);
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        final IWoodTyped wood = this.func_179223_d();
        final int meta = itemstack.func_77960_j();
        final IWoodType woodType = wood.getWoodType(meta);
        return WoodHelper.getDisplayName(wood, woodType);
    }
    
    public int getItemBurnTime(final ItemStack itemStack) {
        final B block = this.func_179223_d();
        if (block.isFireproof()) {
            return 0;
        }
        return 300;
    }
}
