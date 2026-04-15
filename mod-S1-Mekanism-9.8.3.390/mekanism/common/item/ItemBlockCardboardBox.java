// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import mekanism.common.util.ItemDataUtils;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import mekanism.common.tile.TileEntityCardboardBox;
import mekanism.common.MekanismBlocks;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.MekanismAPI;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.block.BlockCardboardBox;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockCardboardBox extends ItemBlock
{
    private static boolean isMonitoring;
    public Block metaBlock;
    
    public ItemBlockCardboardBox(final Block block) {
        super(block);
        this.func_77625_d(16);
        this.metaBlock = block;
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemstack, final World world, @Nonnull final List<String> list, @Nonnull final ITooltipFlag flag) {
        list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.blockData") + ": " + LangUtils.transYesNo(this.getBlockData(itemstack) != null));
        final BlockCardboardBox.BlockData data = this.getBlockData(itemstack);
        if (data != null) {
            try {
                list.add(LangUtils.localize("tooltip.block") + ": " + new ItemStack(data.block, 1, data.meta).func_82833_r());
                list.add(LangUtils.localize("tooltip.meta") + ": " + data.meta);
                if (data.tileTag != null) {
                    list.add(LangUtils.localize("tooltip.tile") + ": " + data.tileTag.func_74779_i("id"));
                }
            }
            catch (final Exception ex) {}
        }
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    @Nonnull
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_70093_af() && !world.func_175623_d(pos) && stack.func_77952_i() == 0) {
            final IBlockState state = world.func_180495_p(pos);
            final Block block = state.func_177230_c();
            final int meta = block.func_176201_c(state);
            if (!world.field_72995_K && MekanismAPI.isBlockCompatible(block, meta) && state.func_185887_b(world, pos) != -1.0f) {
                final BlockCardboardBox.BlockData data = new BlockCardboardBox.BlockData();
                data.block = block;
                data.meta = meta;
                ItemBlockCardboardBox.isMonitoring = true;
                if (world.func_175625_s(pos) != null) {
                    final TileEntity tile = world.func_175625_s(pos);
                    final NBTTagCompound tag = new NBTTagCompound();
                    tile.func_189515_b(tag);
                    data.tileTag = tag;
                }
                if (!player.field_71075_bZ.field_75098_d) {
                    stack.func_190918_g(1);
                }
                world.func_175698_g(pos);
                world.func_175656_a(pos, MekanismBlocks.CardboardBox.func_176203_a(1));
                ItemBlockCardboardBox.isMonitoring = false;
                final TileEntityCardboardBox tileEntity = (TileEntityCardboardBox)world.func_175625_s(pos);
                if (tileEntity != null) {
                    tileEntity.storedData = data;
                }
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    public boolean placeBlockAt(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, final World world, @Nonnull final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, @Nonnull final IBlockState state) {
        if (world.field_72995_K) {
            return true;
        }
        final boolean place = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, state);
        if (place) {
            final TileEntityCardboardBox tileEntity = (TileEntityCardboardBox)world.func_175625_s(pos);
            if (tileEntity != null) {
                tileEntity.storedData = this.getBlockData(stack);
            }
        }
        return place;
    }
    
    public void setBlockData(final ItemStack itemstack, final BlockCardboardBox.BlockData data) {
        ItemDataUtils.setCompound(itemstack, "blockData", data.write(new NBTTagCompound()));
    }
    
    public BlockCardboardBox.BlockData getBlockData(final ItemStack itemstack) {
        if (!ItemDataUtils.hasData(itemstack, "blockData")) {
            return null;
        }
        return BlockCardboardBox.BlockData.read(ItemDataUtils.getCompound(itemstack, "blockData"));
    }
    
    @SubscribeEvent
    public void onEntitySpawn(final EntityJoinWorldEvent event) {
        if (event.getEntity() instanceof EntityItem && ItemBlockCardboardBox.isMonitoring) {
            event.setCanceled(true);
        }
    }
    
    public int getItemStackLimit(final ItemStack stack) {
        final BlockCardboardBox.BlockData blockData = this.getBlockData(stack);
        if (blockData != null) {
            return 1;
        }
        return super.getItemStackLimit(stack);
    }
}
