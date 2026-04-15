// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.devices;

import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.init.Blocks;
import thaumcraft.common.lib.utils.BlockStateUtils;
import thaumcraft.api.blocks.BlocksTC;
import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thaumcraft.common.blocks.IBlockFacingHorizontal;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TilePrimordialAccretionChamber;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockDeviceTW;

public class BlockPrimordialAccretionChamber extends BlockDeviceTW<TilePrimordialAccretionChamber> implements IBlockFacingHorizontal
{
    public static boolean ignoreDestroy;
    
    public BlockPrimordialAccretionChamber() {
        super(Material.field_151573_f, TilePrimordialAccretionChamber.class, "primordial_accretion_chamber");
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149715_a(0.9f);
        this.func_149647_a((CreativeTabs)null);
    }
    
    public boolean rotateBlock(final World world, final BlockPos pos, final EnumFacing axis) {
        return false;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0);
    }
    
    @Override
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT_MIPPED;
    }
    
    @Override
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        IBlockState bs = this.func_176223_P();
        bs = bs.func_177226_a((IProperty)IBlockFacingHorizontal.FACING, (Comparable)placer.func_174811_aO().func_176734_d());
        return bs;
    }
    
    public static void destroyChamber(final World world, final BlockPos pos, final IBlockState state, final BlockPos startPos) {
        if (BlockPrimordialAccretionChamber.ignoreDestroy || world.field_72995_K) {
            return;
        }
        BlockPrimordialAccretionChamber.ignoreDestroy = true;
        for (int i = -1; i <= 1; ++i) {
            for (int j = -1; j <= 1; ++j) {
                for (int k = -1; k <= 1; ++k) {
                    final BlockPos blockPos = pos.func_177982_a(i, j, k);
                    if (blockPos != startPos) {
                        final IBlockState bs = world.func_180495_p(blockPos);
                        if (bs.func_177230_c() == BlocksTW.PLACEHOLDER_THAUMIUM_BLOCK) {
                            world.func_175656_a(blockPos, BlocksTC.metalBlockThaumium.func_176223_P());
                        }
                        else if (bs.func_177230_c() == BlocksTW.PLACEHOLDER_VOID_METAL_BLOCK) {
                            world.func_175656_a(blockPos, BlocksTC.metalBlockVoid.func_176223_P());
                        }
                        else if (bs.func_177230_c() == BlocksTW.PLACEHOLDER_ADV_ALCH_CONSTRUCT) {
                            world.func_175656_a(blockPos, BlocksTC.metalAlchemicalAdvanced.func_176223_P());
                        }
                    }
                }
            }
        }
        if (world.func_175623_d(pos.func_177972_a(BlockStateUtils.getFacing(state).func_176734_d()))) {
            world.func_175656_a(pos.func_177972_a(BlockStateUtils.getFacing(state).func_176734_d()), Blocks.field_150411_aY.func_176223_P());
        }
        world.func_175656_a(pos, BlocksTW.FLUID_QUICKSILVER.func_176223_P());
        BlockPrimordialAccretionChamber.ignoreDestroy = false;
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150899_d(0);
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        destroyChamber(worldIn, pos, state, pos);
        super.func_180663_b(worldIn, pos, state);
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        if (entityIn.field_70165_t < pos.func_177958_n() + 0.3f) {
            entityIn.field_70159_w += 1.0E-4;
        }
        if (entityIn.field_70165_t > pos.func_177958_n() + 0.7f) {
            entityIn.field_70159_w -= 1.0E-4;
        }
        if (entityIn.field_70161_v < pos.func_177952_p() + 0.3f) {
            entityIn.field_70179_y += 1.0E-4;
        }
        if (entityIn.field_70161_v > pos.func_177952_p() + 0.7f) {
            entityIn.field_70179_y -= 1.0E-4;
        }
        if (!worldIn.field_72995_K && entityIn.field_70173_aa % 10 == 0) {
            if (entityIn instanceof EntityItem) {
                entityIn.field_70181_x = 0.025;
                if (entityIn.field_70122_E) {
                    final TilePrimordialAccretionChamber tpac = (TilePrimordialAccretionChamber)worldIn.func_175625_s(pos);
                    ((EntityItem)entityIn).func_92058_a(tpac.addItemsToInventory(((EntityItem)entityIn).func_92059_d()));
                }
            }
            else if (entityIn instanceof EntityLivingBase) {
                ((EntityLivingBase)entityIn).func_70690_d(new PotionEffect(MobEffects.field_76436_u, 100));
            }
        }
        super.func_180634_a(worldIn, pos, state, entityIn);
    }
    
    static {
        BlockPrimordialAccretionChamber.ignoreDestroy = false;
    }
}
