// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.design.blocks.DesignBlock;
import binnie.design.DesignHelper;
import binnie.core.block.TileEntityMetadata;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import binnie.design.blocks.BlockDesign;
import forestry.core.items.IColoredItem;
import binnie.core.block.ItemMetadata;

public class ItemDesign extends ItemMetadata implements IColoredItem
{
    public ItemDesign(final BlockDesign block) {
        super((Block)block);
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        final DesignBlock block = DesignHelper.getDesignBlock(((BlockDesign)this.field_150939_a).getDesignSystem(), TileEntityMetadata.getItemDamage(stack));
        if (tintIndex > 0) {
            return block.getSecondaryColour();
        }
        return block.getPrimaryColour();
    }
}
