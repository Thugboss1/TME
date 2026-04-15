// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import forestry.core.items.IColoredItem;
import forestry.apiculture.blocks.BlockCandle;
import forestry.core.items.ItemBlockForestry;

public class ItemBlockCandle extends ItemBlockForestry<BlockCandle> implements IColoredItem
{
    public ItemBlockCandle(final BlockCandle block) {
        super((Block)block);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getColorFromItemstack(final ItemStack stack, final int pass) {
        int value = 16777215;
        if (pass == 1 && stack.func_77978_p() != null) {
            final NBTTagCompound tag = stack.func_77978_p();
            if (tag.func_74764_b("colour")) {
                value = tag.func_74762_e("colour");
            }
        }
        return value;
    }
    
    @Override
    public String func_77667_c(final ItemStack itemStack) {
        String value = this.func_179223_d().func_149739_a();
        if (itemStack.func_77978_p() != null && itemStack.func_77978_p().func_74764_b("colour")) {
            value += ".dyed";
        }
        if (BlockCandle.isLit(itemStack)) {
            value += ".lit";
        }
        else {
            value += ".stump";
        }
        return value;
    }
}
