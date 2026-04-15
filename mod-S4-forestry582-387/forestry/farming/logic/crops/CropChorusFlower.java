// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.crops;

import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketFXSignal;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;

public class CropChorusFlower extends Crop
{
    private static final IBlockState BLOCK_STATE;
    
    public CropChorusFlower(final World world, final BlockPos position) {
        super(world, position);
    }
    
    @Override
    protected boolean isCrop(final World world, final BlockPos pos) {
        return world.func_180495_p(pos).func_177230_c() == Blocks.field_185766_cS;
    }
    
    @Override
    protected NonNullList<ItemStack> harvestBlock(final World world, final BlockPos pos) {
        final NonNullList<ItemStack> harvested = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        harvested.add((Object)new ItemStack(Blocks.field_185766_cS));
        final float chance = ForgeEventFactory.fireBlockHarvesting((List)harvested, world, pos, CropChorusFlower.BLOCK_STATE, 0, 1.0f, false, (EntityPlayer)null);
        harvested.removeIf(next -> world.field_73012_v.nextFloat() > chance);
        final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.VisualFXType.BLOCK_BREAK, PacketFXSignal.SoundFXType.BLOCK_BREAK, pos, CropChorusFlower.BLOCK_STATE);
        NetworkUtil.sendNetworkPacket(packet, pos, world);
        world.func_175698_g(pos);
        return harvested;
    }
    
    static {
        BLOCK_STATE = Blocks.field_185766_cS.func_176223_P();
    }
}
