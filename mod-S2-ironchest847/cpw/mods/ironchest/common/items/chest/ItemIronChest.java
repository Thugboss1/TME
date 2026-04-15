// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.items.chest;

import java.util.Locale;
import cpw.mods.ironchest.common.blocks.chest.IronChestType;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemIronChest extends ItemBlock
{
    public ItemIronChest(final Block block) {
        super(block);
        this.setRegistryName(block.getRegistryName());
        this.func_77656_e(0);
        this.func_77627_a(true);
    }
    
    public int func_77647_b(final int meta) {
        return meta;
    }
    
    public String func_77667_c(final ItemStack itemstack) {
        final int meta = itemstack.func_77960_j();
        if (meta < IronChestType.VALUES.length) {
            return "tile.ironchest.chest." + IronChestType.VALUES[itemstack.func_77960_j()].name().toLowerCase(Locale.US);
        }
        return super.func_77667_c(itemstack);
    }
}
