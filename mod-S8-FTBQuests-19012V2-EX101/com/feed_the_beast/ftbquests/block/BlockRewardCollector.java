// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import net.minecraft.block.Block;
import net.minecraft.inventory.InventoryHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import com.feed_the_beast.ftbquests.tile.TileRewardCollector;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import com.feed_the_beast.ftblib.lib.block.BlockSpecialDrop;

public class BlockRewardCollector extends BlockSpecialDrop
{
    public BlockRewardCollector() {
        super(Material.field_151575_d, MapColor.field_151663_o);
        this.func_149711_c(1.8f);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new TileRewardCollector();
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileRewardCollector) {
            final TileRewardCollector tile = (TileRewardCollector)tileEntity;
            tile.owner = placer.func_110124_au();
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileRewardCollector && player instanceof EntityPlayerMP) {
            ((TileRewardCollector)tileEntity).onRightClick((EntityPlayerMP)player);
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add(I18n.func_135052_a("tile.ftbquests.reward_collector.tooltip", new Object[0]));
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileRewardCollector) {
            for (int i = 0; i < ((TileRewardCollector)tileEntity).inventory.getSlots(); ++i) {
                InventoryHelper.func_180173_a(world, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), ((TileRewardCollector)tileEntity).inventory.getStackInSlot(i));
            }
            world.func_175666_e(pos, (Block)this);
        }
        super.func_180663_b(world, pos, state);
    }
}
