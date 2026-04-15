// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.botany.ceramic.brick.CeramicBrickPair;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import binnie.botany.blocks.BlockCeramicBrick;
import forestry.core.items.IColoredItem;
import net.minecraft.item.ItemBlock;

public class ItemCeramicBrick extends ItemBlock implements IColoredItem
{
    public ItemCeramicBrick(final BlockCeramicBrick block) {
        super((Block)block);
        this.func_77627_a(true);
    }
    
    public int func_77647_b(final int metadata) {
        return metadata;
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        final CeramicBrickPair ceramic = new CeramicBrickPair(stack);
        if (tintIndex == 1) {
            return ceramic.getColorFirst().getFlowerColorAllele().getColor(false);
        }
        if (tintIndex == 2) {
            return ceramic.getColorSecond().getFlowerColorAllele().getColor(false);
        }
        return 16777215;
    }
    
    @SideOnly(Side.CLIENT)
    public String func_77653_i(final ItemStack itemStack) {
        return new CeramicBrickPair(itemStack).getName();
    }
}
