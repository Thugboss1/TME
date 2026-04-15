// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.crops;

import net.minecraft.init.Blocks;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketFXSignal;
import forestry.core.ModuleCore;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import forestry.core.blocks.BlockBogEarth;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class CropPeat extends Crop
{
    public CropPeat(final World world, final BlockPos position) {
        super(world, position);
    }
    
    @Override
    protected boolean isCrop(final World world, final BlockPos pos) {
        final Block block = world.func_180495_p(pos).func_177230_c();
        if (!(block instanceof BlockBogEarth)) {
            return false;
        }
        final IBlockState blockState = world.func_180495_p(pos);
        final BlockBogEarth.SoilType soilType = BlockBogEarth.getTypeFromState(blockState);
        return soilType == BlockBogEarth.SoilType.PEAT;
    }
    
    @Override
    protected NonNullList<ItemStack> harvestBlock(final World world, final BlockPos pos) {
        final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        drops.add((Object)ModuleCore.getItems().peat.getItemStack());
        final IBlockState blockState = world.func_180495_p(pos);
        final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.VisualFXType.BLOCK_BREAK, PacketFXSignal.SoundFXType.BLOCK_BREAK, pos, blockState);
        NetworkUtil.sendNetworkPacket(packet, pos, world);
        world.func_180501_a(pos, Blocks.field_150346_d.func_176223_P(), 2);
        return drops;
    }
}
