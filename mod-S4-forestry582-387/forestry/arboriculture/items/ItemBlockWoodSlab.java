// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.items;

import forestry.arboriculture.IWoodTyped;
import forestry.arboriculture.WoodHelper;
import forestry.api.arboriculture.IWoodType;
import net.minecraft.item.ItemStack;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.Block;
import forestry.arboriculture.blocks.BlockForestrySlab;
import net.minecraft.item.ItemSlab;

public class ItemBlockWoodSlab extends ItemSlab
{
    public ItemBlockWoodSlab(final BlockForestrySlab block, final BlockForestrySlab slab, final BlockForestrySlab doubleSlab) {
        super((Block)block, (BlockSlab)slab, (BlockSlab)doubleSlab);
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        final BlockForestrySlab<?> wood = (BlockForestrySlab<?>)this.func_179223_d();
        final int meta = itemstack.func_77960_j();
        final IWoodType woodType = (IWoodType)wood.getWoodType(meta);
        return WoodHelper.getDisplayName(wood, woodType);
    }
    
    public int getItemBurnTime(final ItemStack itemStack) {
        final BlockForestrySlab forestrySlab = (BlockForestrySlab)this.field_150939_a;
        if (forestrySlab.isFireproof()) {
            return 0;
        }
        return 150;
    }
}
