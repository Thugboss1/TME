// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks;

import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockIEStairs extends ItemBlock
{
    public ItemBlockIEStairs(final Block b) {
        super(b);
    }
    
    public int func_77647_b(final int damageValue) {
        return damageValue;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> itemList) {
        if (this.func_194125_a(tab)) {
            this.field_150939_a.func_149666_a(tab, (NonNullList)itemList);
        }
    }
    
    public String func_77667_c(final ItemStack itemstack) {
        return super.func_77667_c(itemstack);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag tooltipFlag) {
        if (((BlockIEStairs)this.field_150939_a).hasFlavour) {
            tooltip.add(I18n.func_135052_a("desc.immersiveengineering.flavour." + ((BlockIEStairs)this.field_150939_a).name, new Object[0]));
        }
    }
}
