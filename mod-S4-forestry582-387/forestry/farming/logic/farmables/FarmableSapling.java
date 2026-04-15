// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import java.util.Collection;
import net.minecraft.util.NonNullList;
import forestry.api.farming.IFarmableInfo;
import forestry.farming.logic.crops.CropDestroy;
import net.minecraft.world.IBlockAccess;
import forestry.api.farming.ICrop;
import net.minecraft.block.state.IBlockState;
import forestry.core.utils.NetworkUtil;
import net.minecraft.init.Blocks;
import forestry.core.network.packets.PacketFXSignal;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmable;

public class FarmableSapling implements IFarmable
{
    protected final ItemStack germling;
    protected final boolean ignoreMetadata;
    protected final Block saplingBlock;
    protected final ItemStack[] windfall;
    
    public FarmableSapling(final ItemStack germling, final ItemStack[] windfall) {
        this(germling, windfall, true);
    }
    
    public FarmableSapling(final ItemStack germling, final ItemStack[] windfall, final boolean addSubItems) {
        this.germling = germling;
        this.windfall = windfall;
        this.saplingBlock = ItemStackUtil.getBlock(germling);
        this.ignoreMetadata = addSubItems;
    }
    
    @Override
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        final ItemStack copy = germling.func_77946_l();
        player.func_184611_a(EnumHand.MAIN_HAND, copy);
        final EnumActionResult actionResult = copy.func_179546_a(player, world, pos.func_177977_b(), EnumHand.MAIN_HAND, EnumFacing.UP, 0.0f, 0.0f, 0.0f);
        player.func_184611_a(EnumHand.MAIN_HAND, ItemStack.field_190927_a);
        if (actionResult == EnumActionResult.SUCCESS) {
            final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.SoundFXType.BLOCK_PLACE, pos, Blocks.field_150345_g.func_176223_P());
            NetworkUtil.sendNetworkPacket(packet, pos, world);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean isSaplingAt(final World world, final BlockPos pos, final IBlockState blockState) {
        return blockState.func_177230_c() == this.saplingBlock;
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
        if (this.ignoreMetadata) {
            return ItemStack.func_179545_c(this.germling, new ItemStack(itemstack.func_77973_b()));
        }
        return ItemStack.func_179545_c(this.germling, itemstack);
    }
    
    @Override
    public void addInformation(final IFarmableInfo info) {
        final NonNullList<ItemStack> germlings = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        if (this.ignoreMetadata) {
            final Item germlingItem = this.germling.func_77973_b();
            final CreativeTabs tab = germlingItem.func_77640_w();
            if (tab != null) {
                germlingItem.func_150895_a(tab, (NonNullList)germlings);
            }
        }
        if (germlings.isEmpty()) {
            germlings.add((Object)this.germling);
        }
        info.addGermlings((Collection<ItemStack>)germlings);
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
