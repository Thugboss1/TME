// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.items.shulker;

import java.util.Locale;
import cpw.mods.ironchest.common.blocks.shulker.IronShulkerBoxType;
import net.minecraft.item.ItemStack;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemIronShulkerBox extends ItemBlock
{
    private final String colorName;
    
    public ItemIronShulkerBox(final Block block, final EnumDyeColor colorIn) {
        super(block);
        this.setRegistryName(block.getRegistryName());
        this.func_77656_e(0);
        this.func_77627_a(true);
        this.func_77625_d(1);
        this.colorName = colorIn.func_176610_l();
    }
    
    public int func_77647_b(final int meta) {
        return meta;
    }
    
    public String func_77667_c(final ItemStack itemstack) {
        final int meta = itemstack.func_77960_j();
        if (meta < IronShulkerBoxType.VALUES.length) {
            return "tile.ironchest.shulker_box." + IronShulkerBoxType.VALUES[itemstack.func_77960_j()].name().toLowerCase(Locale.US) + "." + this.colorName;
        }
        return super.func_77667_c(itemstack);
    }
}
