// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import javax.annotation.Nullable;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.tile.routing.TileInputRoutingNode;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BlockInputRoutingNode extends BlockRoutingNode
{
    public BlockInputRoutingNode() {
        this.func_149663_c("bloodmagic.inputRouting");
    }
    
    @Override
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileInputRoutingNode) {
            ((TileInputRoutingNode)tile).removeAllConnections();
            ((TileInputRoutingNode)tile).dropItems();
        }
        super.func_180663_b(world, pos, state);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.func_175625_s(pos) instanceof TileInputRoutingNode) {
            player.openGui((Object)BloodMagic.instance, 2, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileInputRoutingNode();
    }
}
