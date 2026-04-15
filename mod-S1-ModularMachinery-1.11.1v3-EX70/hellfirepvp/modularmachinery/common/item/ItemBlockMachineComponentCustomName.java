// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.item;

import hellfirepvp.modularmachinery.common.data.Config;
import hellfirepvp.modularmachinery.common.block.BlockMachineComponent;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;

public class ItemBlockMachineComponentCustomName extends ItemBlockCustomName implements ItemDynamicColor
{
    public ItemBlockMachineComponentCustomName(final Block block) {
        super(block);
    }
    
    @Override
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        if (stack.func_190926_b()) {
            return 0;
        }
        if (stack.func_77973_b() instanceof ItemBlock && ((ItemBlock)stack.func_77973_b()).func_179223_d() instanceof BlockMachineComponent) {
            return Config.machineColor;
        }
        return 0;
    }
}
