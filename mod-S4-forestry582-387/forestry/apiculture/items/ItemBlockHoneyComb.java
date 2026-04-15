// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import forestry.core.items.IColoredItem;
import forestry.apiculture.blocks.BlockHoneyComb;
import forestry.core.items.ItemBlockForestry;

public class ItemBlockHoneyComb extends ItemBlockForestry<BlockHoneyComb> implements IColoredItem
{
    public ItemBlockHoneyComb(final BlockHoneyComb block) {
        super(block);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        final int meta = stack.func_77960_j();
        final EnumHoneyComb honeyComb = EnumHoneyComb.get(this.func_179223_d().minMeta + meta);
        if (tintIndex == 1) {
            return honeyComb.primaryColor;
        }
        return honeyComb.secondaryColor;
    }
}
