// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.botany.api.genetics.EnumFlowerColor;
import binnie.core.block.TileEntityMetadata;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import forestry.core.items.IColoredItem;
import binnie.core.block.ItemMetadata;

public class ItemStainedGlass extends ItemMetadata implements IColoredItem
{
    public ItemStainedGlass(final Block block) {
        super(block);
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        final EnumFlowerColor color = EnumFlowerColor.get(TileEntityMetadata.getItemDamage(stack));
        return color.getFlowerColorAllele().getColor(false);
    }
}
