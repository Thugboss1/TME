// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.crops;

import net.minecraft.block.Block;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketFXSignal;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;

public class CropDestroyDouble extends Crop
{
    protected final IBlockState blockState;
    protected final IBlockState blockStateUp;
    @Nullable
    protected final IBlockState replantState;
    
    public CropDestroyDouble(final World world, final IBlockState blockState, final IBlockState blockStateUp, final BlockPos position, @Nullable final IBlockState replantState) {
        super(world, position);
        this.blockState = blockState;
        this.blockStateUp = blockStateUp;
        this.replantState = replantState;
    }
    
    @Override
    protected boolean isCrop(final World world, final BlockPos pos) {
        return world.func_180495_p(pos) == this.blockState;
    }
    
    @Override
    protected NonNullList<ItemStack> harvestBlock(final World world, final BlockPos pos) {
        final Block block = this.blockState.func_177230_c();
        final Block blockUp = this.blockStateUp.func_177230_c();
        final NonNullList<ItemStack> harvested = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        block.getDrops((NonNullList)harvested, (IBlockAccess)world, pos, this.blockState, 0);
        blockUp.getDrops((NonNullList)harvested, (IBlockAccess)world, pos.func_177984_a(), this.blockStateUp, 0);
        final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.VisualFXType.BLOCK_BREAK, PacketFXSignal.SoundFXType.BLOCK_BREAK, pos, this.blockState);
        NetworkUtil.sendNetworkPacket(packet, pos, world);
        world.func_175698_g(pos.func_177984_a());
        if (this.replantState != null) {
            world.func_180501_a(pos, this.replantState, 2);
        }
        else {
            world.func_175698_g(pos);
        }
        return harvested;
    }
    
    @Override
    public String toString() {
        return String.format("CropDestroyDouble [ position: [ %s ]; block: %s ]", this.position.toString(), this.blockState);
    }
}
