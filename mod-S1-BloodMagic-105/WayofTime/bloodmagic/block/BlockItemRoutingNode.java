// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import javax.annotation.Nullable;
import WayofTime.bloodmagic.tile.routing.TileItemRoutingNode;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.tile.routing.TileRoutingNode;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BlockItemRoutingNode extends BlockRoutingNode
{
    public BlockItemRoutingNode() {
        this.func_149663_c("bloodmagic.itemRouting");
    }
    
    @Override
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileRoutingNode) {
            ((TileRoutingNode)tile).removeAllConnections();
        }
        super.func_180663_b(world, pos, state);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileItemRoutingNode();
    }
}
