// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.crops;

import java.util.Iterator;
import net.minecraft.block.Block;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketFXSignal;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;

public class CropDestroy extends Crop
{
    protected final IBlockState blockState;
    @Nullable
    protected final IBlockState replantState;
    protected final ItemStack germling;
    
    public CropDestroy(final World world, final IBlockState blockState, final BlockPos position, @Nullable final IBlockState replantState) {
        this(world, blockState, position, replantState, ItemStack.field_190927_a);
    }
    
    public CropDestroy(final World world, final IBlockState blockState, final BlockPos position, @Nullable final IBlockState replantState, final ItemStack germling) {
        super(world, position);
        this.blockState = blockState;
        this.replantState = replantState;
        this.germling = germling;
    }
    
    @Override
    protected boolean isCrop(final World world, final BlockPos pos) {
        return world.func_180495_p(pos) == this.blockState;
    }
    
    @Override
    protected NonNullList<ItemStack> harvestBlock(final World world, final BlockPos pos) {
        final Block block = this.blockState.func_177230_c();
        final List<ItemStack> harvested = block.getDrops((IBlockAccess)world, pos, this.blockState, 0);
        final float chance = ForgeEventFactory.fireBlockHarvesting((List)harvested, world, pos, this.blockState, 0, 1.0f, false, (EntityPlayer)null);
        boolean removedSeed = this.germling.func_190926_b();
        final Iterator<ItemStack> dropIterator = harvested.iterator();
        while (dropIterator.hasNext()) {
            final ItemStack next = dropIterator.next();
            if (world.field_73012_v.nextFloat() <= chance) {
                if (removedSeed || !ItemStackUtil.isIdenticalItem(next, this.germling)) {
                    continue;
                }
                next.func_190918_g(1);
                if (next.func_190926_b()) {
                    dropIterator.remove();
                }
                removedSeed = true;
            }
            else {
                dropIterator.remove();
            }
        }
        final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.VisualFXType.BLOCK_BREAK, PacketFXSignal.SoundFXType.BLOCK_BREAK, pos, this.blockState);
        NetworkUtil.sendNetworkPacket(packet, pos, world);
        if (this.replantState != null) {
            world.func_180501_a(pos, this.replantState, 2);
        }
        else {
            world.func_175698_g(pos);
        }
        if (!(harvested instanceof NonNullList)) {
            return (NonNullList<ItemStack>)NonNullList.func_193580_a((Object)ItemStack.field_190927_a, (Object[])harvested.toArray(new ItemStack[0]));
        }
        return (NonNullList<ItemStack>)harvested;
    }
    
    @Override
    public String toString() {
        return String.format("CropDestroy [ position: [ %s ]; block: %s ]", this.position.toString(), this.blockState);
    }
}
