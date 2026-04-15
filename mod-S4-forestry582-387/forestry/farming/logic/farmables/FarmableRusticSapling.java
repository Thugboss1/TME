// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import forestry.api.farming.IFarmableInfo;
import forestry.farming.logic.crops.CropDestroy;
import net.minecraft.world.IBlockAccess;
import forestry.api.farming.ICrop;
import net.minecraft.block.state.IBlockState;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketFXSignal;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import forestry.api.farming.IFarmable;

public class FarmableRusticSapling implements IFarmable
{
    protected final Item germling;
    protected final Block germlingBlock;
    private final ItemStack[] windfall;
    
    public FarmableRusticSapling(final Item germling, final ItemStack[] windfall) {
        this.germling = germling;
        this.germlingBlock = Block.func_149634_a(germling);
        this.windfall = windfall;
    }
    
    @Override
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        final IBlockState blockState = this.germlingBlock.func_176203_a(germling.func_77952_i());
        if (world.func_175656_a(pos, blockState)) {
            final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.SoundFXType.BLOCK_PLACE, pos, blockState);
            NetworkUtil.sendNetworkPacket(packet, pos, world);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean isSaplingAt(final World world, final BlockPos pos, final IBlockState blockState) {
        return blockState.func_177230_c() == this.germlingBlock;
    }
    
    @Override
    public ICrop getCropAt(final World world, final BlockPos pos, final IBlockState blockState) {
        final Block block = blockState.func_177230_c();
        if (!block.isWood((IBlockAccess)world, pos)) {
            return null;
        }
        return new CropDestroy(world, blockState, pos, null);
    }
    
    @Override
    public boolean isGermling(final ItemStack itemstack) {
        return this.germling == itemstack.func_77973_b();
    }
    
    @Override
    public void addInformation(final IFarmableInfo info) {
        info.addGermlings(new ItemStack(this.germling));
        info.addProducts(this.windfall);
    }
    
    @Override
    public boolean isWindfall(final ItemStack itemstack) {
        for (final ItemStack drop : this.windfall) {
            if (drop.func_77969_a(itemstack)) {
                return true;
            }
        }
        return false;
    }
}
