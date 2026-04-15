// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.gadgets.tileentity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityHopper;

public class TileWoodenHopper extends TileEntityHopper
{
    public TileWoodenHopper() {
        this.field_145900_a = NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
    }
    
    public void func_145896_c(final int ticks) {
        super.func_145896_c(ticks * 2);
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
}
