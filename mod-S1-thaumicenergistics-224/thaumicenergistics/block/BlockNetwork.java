// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.block;

import appeng.api.networking.IGridNode;
import net.minecraft.tileentity.TileEntity;
import appeng.api.AEApi;
import net.minecraft.entity.player.EntityPlayer;
import thaumicenergistics.tile.TileNetwork;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.ITileEntityProvider;

public abstract class BlockNetwork extends BlockBase implements ITileEntityProvider
{
    public BlockNetwork(final String id) {
        super(id);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(world, pos, state, placer, stack);
        if (world.field_72995_K) {
            return;
        }
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileNetwork && placer instanceof EntityPlayer) {
            final IGridNode node = ((TileNetwork)te).getActionableNode();
            node.setPlayerID(AEApi.instance().registries().players().getID((EntityPlayer)placer));
        }
    }
}
