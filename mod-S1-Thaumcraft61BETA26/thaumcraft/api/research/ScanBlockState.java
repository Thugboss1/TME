// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.research;

import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;

public class ScanBlockState implements IScanThing
{
    String research;
    IBlockState blockState;
    
    public ScanBlockState(final IBlockState blockState) {
        this.research = "!" + blockState.toString();
        this.blockState = blockState;
    }
    
    public ScanBlockState(final String research, final IBlockState blockState) {
        this.research = research;
        this.blockState = blockState;
    }
    
    public ScanBlockState(final String research, final IBlockState blockState, final boolean item) {
        this.research = research;
        this.blockState = blockState;
        if (item) {
            ScanningManager.addScannableThing(new ScanItem(research, new ItemStack(blockState.func_177230_c(), 1, blockState.func_177230_c().func_176201_c(blockState))));
        }
    }
    
    @Override
    public boolean checkThing(final EntityPlayer player, final Object obj) {
        return obj != null && obj instanceof BlockPos && player.field_70170_p.func_180495_p((BlockPos)obj) == this.blockState;
    }
    
    @Override
    public String getResearchKey(final EntityPlayer player, final Object object) {
        return this.research;
    }
}
