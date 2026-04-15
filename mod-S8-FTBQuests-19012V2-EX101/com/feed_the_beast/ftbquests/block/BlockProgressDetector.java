// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.quest.QuestObject;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import com.feed_the_beast.ftbquests.tile.TileProgressDetector;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockProgressDetector extends Block
{
    public BlockProgressDetector() {
        super(Material.field_151573_f);
        this.func_149711_c(1.0f);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new TileProgressDetector();
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final ItemStack stack = new ItemStack((Block)this);
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileProgressDetector) {
            ((TileProgressDetector)tileEntity).writeToItem(stack);
        }
        return stack;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileProgressDetector) {
                ((TileProgressDetector)tileEntity).editConfig((EntityPlayerMP)player);
            }
        }
        return true;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileProgressDetector) {
            final TileProgressDetector tile = (TileProgressDetector)tileEntity;
            tile.readFromItem(stack);
            tile.setIDFromPlacer(placer);
            if (tile.object == 0) {
                tile.object = 1;
            }
        }
    }
    
    @Deprecated
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    @Deprecated
    public int func_180656_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileProgressDetector) {
            return ((TileProgressDetector)tileEntity).redstoneOutput;
        }
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (world == null || !ClientQuestFile.exists()) {
            return;
        }
        final NBTTagCompound nbt = stack.func_77978_p();
        final QuestObject object = (nbt == null) ? null : ClientQuestFile.INSTANCE.get(nbt.func_74762_e("Object"));
        if (object != null) {
            tooltip.add(object.getYellowDisplayName());
        }
    }
}
