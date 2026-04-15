// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.wood;

import forestry.api.arboriculture.IWoodType;
import forestry.arboriculture.IWoodTyped;
import binnie.extratrees.wood.WoodManager;
import net.minecraft.item.ItemStack;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.Block;
import net.minecraft.item.ItemSlab;

public class ItemETSlab extends ItemSlab
{
    public ItemETSlab(final BlockETSlab block, final BlockETSlab slab, final BlockETSlab doubleSlab) {
        super((Block)block, (BlockSlab)slab, (BlockSlab)doubleSlab);
        this.setRegistryName(block.getRegistryName());
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        final BlockETSlab wood = (BlockETSlab)this.func_179223_d();
        final int meta = itemstack.func_77960_j();
        final IWoodType woodType = (IWoodType)wood.getWoodType(meta);
        return WoodManager.getDisplayName((IWoodTyped)wood, woodType);
    }
    
    public String func_77667_c(final ItemStack stack) {
        final BlockETSlab wood = (BlockETSlab)this.func_179223_d();
        final int meta = stack.func_77960_j();
        final IWoodType woodType = (IWoodType)wood.getWoodType(meta);
        return WoodManager.getDisplayName((IWoodTyped)wood, woodType);
    }
}
