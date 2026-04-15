// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.Explosion;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.feed_the_beast.ftbquests.tile.TileQuestChest;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;

public class BlockQuestChest extends BlockWithHorizontalFacing
{
    private static final AxisAlignedBB AABB;
    
    public BlockQuestChest() {
        super(Material.field_151575_d, MapColor.field_151670_w);
        this.func_149711_c(1.0f);
    }
    
    public boolean isToolEffective(final String type, final IBlockState state) {
        return "axe".equals(type) || "pickaxe".equals(type);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new TileQuestChest();
    }
    
    @Deprecated
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockQuestChest.AABB;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final ItemStack stack = new ItemStack(FTBQuestsItems.CHEST);
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileQuestChest) {
            ((TileQuestChest)tileEntity).writeToItem(stack);
        }
        return stack;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileQuestChest) {
                ((TileQuestChest)tileEntity).openGui((EntityPlayerMP)player);
            }
        }
        return true;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileQuestChest) {
            final TileQuestChest tile = (TileQuestChest)tileEntity;
            tile.readFromItem(stack);
            tile.setIDFromPlacer(placer);
        }
    }
    
    @Deprecated
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileQuestChest && ((TileQuestChest)tileEntity).indestructible) {
            return -1.0f;
        }
        return super.func_176195_g(state, world, pos);
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, @Nullable final Entity exploder, final Explosion explosion) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileQuestChest && ((TileQuestChest)tileEntity).indestructible) {
            return Float.MAX_VALUE;
        }
        return super.getExplosionResistance(world, pos, exploder, explosion);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add(TextFormatting.RED + I18n.func_135052_a("tile.ftbquests.chest.deprecated", new Object[0]));
    }
    
    static {
        AABB = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.875, 0.9375);
    }
}
