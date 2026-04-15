// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.block.base;

import net.minecraft.util.math.MathHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import WayofTime.bloodmagic.block.base.BlockEnum;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.IStringSerializable;

public class ItemBlockEnum<E extends Enum<E> & IStringSerializable> extends ItemBlock
{
    public ItemBlockEnum(final BlockEnum<E> block) {
        super((Block)block);
        if (block.getTypes().length > 1) {
            this.func_77627_a(true);
        }
    }
    
    public BlockEnum<E> getBlock() {
        return (BlockEnum)super.func_179223_d();
    }
    
    public String func_77667_c(final ItemStack stack) {
        return this.getBlock().func_149739_a() + this.getBlock().getTypes()[MathHelper.func_76125_a(stack.func_77952_i(), 0, this.getBlock().getTypes().length - 1)].func_176610_l();
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
}
