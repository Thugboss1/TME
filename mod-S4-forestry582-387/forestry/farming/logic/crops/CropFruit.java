// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.crops;

import net.minecraft.block.state.IBlockState;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketFXSignal;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.api.genetics.IFruitBearer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class CropFruit extends Crop
{
    public CropFruit(final World world, final BlockPos position) {
        super(world, position);
    }
    
    @Override
    protected boolean isCrop(final World world, final BlockPos pos) {
        final IFruitBearer bearer = TileUtil.getTile((IBlockAccess)world, pos, IFruitBearer.class);
        return bearer != null && bearer.hasFruit() && bearer.getRipeness() >= 0.9f;
    }
    
    @Override
    protected NonNullList<ItemStack> harvestBlock(final World world, final BlockPos pos) {
        final IFruitBearer tile = TileUtil.getTile((IBlockAccess)world, pos, IFruitBearer.class);
        if (tile == null) {
            return (NonNullList<ItemStack>)NonNullList.func_191196_a();
        }
        final IBlockState blockState = world.func_180495_p(pos);
        final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.VisualFXType.BLOCK_BREAK, PacketFXSignal.SoundFXType.BLOCK_BREAK, pos, blockState);
        NetworkUtil.sendNetworkPacket(packet, pos, world);
        return tile.pickFruit(ItemStack.field_190927_a);
    }
}
