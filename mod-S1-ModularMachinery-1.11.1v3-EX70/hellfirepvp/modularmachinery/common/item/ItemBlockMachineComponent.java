// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.item;

import hellfirepvp.modularmachinery.common.data.Config;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockMachineComponent extends ItemBlock implements ItemDynamicColor
{
    public ItemBlockMachineComponent(final Block block) {
        super(block);
    }
    
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        if (stack.func_190926_b()) {
            return 0;
        }
        return Config.machineColor;
    }
}
