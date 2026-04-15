// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile.inventory;

import net.bdew.lib.block.HasTE;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public abstract class BreakableInventoryBlock$class
{
    public static void breakBlock(final BreakableInventoryBlock $this, final World world, final BlockPos pos, final IBlockState state) {
        if (!world.field_72995_K) {
            ((HasTE)$this).getTE(world, pos).dropItems();
        }
        $this.net$bdew$lib$tile$inventory$BreakableInventoryBlock$$super$breakBlock(world, pos, state);
    }
    
    public static void $init$(final BreakableInventoryBlock $this) {
    }
}
