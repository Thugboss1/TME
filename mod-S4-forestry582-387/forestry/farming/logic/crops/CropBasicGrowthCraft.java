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
import net.minecraft.block.state.IBlockState;

public class CropBasicGrowthCraft extends Crop
{
    private final IBlockState blockState;
    private final boolean isRice;
    private final boolean isGrape;
    
    public CropBasicGrowthCraft(final World world, final IBlockState blockState, final BlockPos position, final boolean isRice, final boolean isGrape) {
        super(world, position);
        this.blockState = blockState;
        this.isRice = isRice;
        this.isGrape = isGrape;
    }
    
    @Override
    protected boolean isCrop(final World world, final BlockPos pos) {
        return world.func_180495_p(pos) == this.blockState;
    }
    
    @Override
    protected NonNullList<ItemStack> harvestBlock(final World world, final BlockPos pos) {
        final Block block = this.blockState.func_177230_c();
        final NonNullList<ItemStack> harvest = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        block.getDrops((NonNullList)harvest, (IBlockAccess)world, pos, this.blockState, 0);
        if (harvest.size() > 1) {
            harvest.remove(0);
        }
        final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.VisualFXType.BLOCK_BREAK, PacketFXSignal.SoundFXType.BLOCK_BREAK, pos, this.blockState);
        NetworkUtil.sendNetworkPacket(packet, pos, world);
        if (this.isGrape) {
            world.func_175698_g(pos);
        }
        else {
            world.func_180501_a(pos, block.func_176223_P(), 2);
        }
        if (this.isRice) {
            world.func_180501_a(pos.func_177977_b(), block.func_176203_a(7), 2);
        }
        return harvest;
    }
    
    @Override
    public String toString() {
        return String.format("CropBasicGrowthCraft [ position: [ %s ]; block: %s ]", this.position.toString(), this.blockState);
    }
}
