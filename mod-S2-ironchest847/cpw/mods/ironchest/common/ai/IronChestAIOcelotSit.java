// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.ai;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityIronChest;
import cpw.mods.ironchest.common.core.IronChestBlocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.ai.EntityAIOcelotSit;

public class IronChestAIOcelotSit extends EntityAIOcelotSit
{
    public IronChestAIOcelotSit(final EntityOcelot ocelotIn, final float speedIn) {
        super(ocelotIn, (double)speedIn);
    }
    
    protected boolean func_179488_a(final World worldIn, final BlockPos pos) {
        if (!worldIn.func_175623_d(pos.func_177984_a())) {
            return false;
        }
        final IBlockState iblockstate = worldIn.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        if (block == IronChestBlocks.ironChestBlock) {
            final TileEntity tileentity = worldIn.func_175625_s(pos);
            if (tileentity instanceof TileEntityIronChest && ((TileEntityIronChest)tileentity).numPlayersUsing < 1) {
                return true;
            }
        }
        return super.func_179488_a(worldIn, pos);
    }
}
