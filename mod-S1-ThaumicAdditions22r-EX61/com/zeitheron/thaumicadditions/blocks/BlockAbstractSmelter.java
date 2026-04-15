// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumParticleTypes;
import java.util.Random;
import thaumcraft.api.aura.AuraHelper;
import com.zeitheron.thaumicadditions.tiles.TileAbstractSmelter;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.world.IBlockAccess;
import com.zeitheron.hammercore.internal.GuiManager;
import com.zeitheron.hammercore.tile.TileSyncable;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.utils.base.Cast;
import thaumcraft.common.tiles.essentia.TileSmelter;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import com.zeitheron.hammercore.internal.blocks.base.IBlockHorizontal;
import com.zeitheron.hammercore.internal.blocks.base.IBlockEnableable;
import com.zeitheron.thaumicadditions.tiles.TileSmelterImpl;
import com.zeitheron.hammercore.internal.blocks.base.BlockDeviceHC;

public class BlockAbstractSmelter extends BlockDeviceHC<TileSmelterImpl> implements IBlockEnableable, IBlockHorizontal
{
    public float efficiency;
    public int speed;
    public int capacity;
    
    public BlockAbstractSmelter(final String name, final float efficiency, final int speed, final int capacity) {
        super(Material.field_151573_f, (Class)TileSmelterImpl.class, name);
        this.efficiency = efficiency;
        this.capacity = capacity;
        this.speed = speed;
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)IBlockHorizontal.FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)IBlockEnableable.ENABLED, (Comparable)false));
    }
    
    public Class<TileSmelterImpl> getTileClass() {
        return TileSmelterImpl.class;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileSmelterImpl(this.efficiency, this.speed, this.capacity);
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)IBlockHorizontal.FACING, (Comparable)placer.func_174811_aO().func_176734_d()).func_177226_a((IProperty)IBlockEnableable.ENABLED, (Comparable)false);
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos pos2) {
        final TileSmelter te = (TileSmelter)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileSmelter.class);
        if (te != null) {
            te.checkNeighbours();
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        GuiManager.openGui(player, (TileSyncable)Cast.cast((Object)world.func_175625_s(pos), (Class)TileSyncable.class));
        return true;
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return WorldUtil.isEnabled(world.func_180495_p(pos).func_177230_c().func_176201_c(world.func_180495_p(pos))) ? 13 : super.getLightValue(state, world, pos);
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final IInventory te = (IInventory)Cast.cast((Object)world.func_175625_s(pos), (Class)IInventory.class);
        if (te != null) {
            return Container.func_94526_b(te);
        }
        return 0;
    }
    
    public static void setFurnaceState(final World world, final BlockPos pos, final boolean state) {
        if (state == WorldUtil.isEnabled(world.func_180495_p(pos))) {
            return;
        }
        final TileEntity tileentity = world.func_175625_s(pos);
        BlockAbstractSmelter.keepInventory = true;
        world.func_180501_a(pos, world.func_180495_p(pos).func_177226_a((IProperty)IBlockEnableable.ENABLED, (Comparable)state), 3);
        if (tileentity != null) {
            tileentity.func_145829_t();
            world.func_175690_a(pos, tileentity);
        }
        BlockAbstractSmelter.keepInventory = false;
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileAbstractSmelter tileentity = (TileAbstractSmelter)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileAbstractSmelter.class);
        if (tileentity != null && !worldIn.field_72995_K && tileentity.vis > 0) {
            final int ess = tileentity.vis;
            tileentity.inv.drop(worldIn, pos);
            AuraHelper.polluteAura(worldIn, pos, (float)ess, true);
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World w, final BlockPos pos, final Random r) {
        if (WorldUtil.isEnabled(state)) {
            final float f = pos.func_177958_n() + 0.5f;
            final float f2 = pos.func_177956_o() + 0.2f + r.nextFloat() * 5.0f / 16.0f;
            final float f3 = pos.func_177952_p() + 0.5f;
            final float f4 = 0.52f;
            final float f5 = r.nextFloat() * 0.5f - 0.25f;
            if (WorldUtil.getFacing(state) == EnumFacing.WEST) {
                w.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(f - f4), (double)f2, (double)(f3 + f5), 0.0, 0.0, 0.0, new int[0]);
                w.func_175688_a(EnumParticleTypes.FLAME, (double)(f - f4), (double)f2, (double)(f3 + f5), 0.0, 0.0, 0.0, new int[0]);
            }
            if (WorldUtil.getFacing(state) == EnumFacing.EAST) {
                w.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(f + f4), (double)f2, (double)(f3 + f5), 0.0, 0.0, 0.0, new int[0]);
                w.func_175688_a(EnumParticleTypes.FLAME, (double)(f + f4), (double)f2, (double)(f3 + f5), 0.0, 0.0, 0.0, new int[0]);
            }
            if (WorldUtil.getFacing(state) == EnumFacing.NORTH) {
                w.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(f + f5), (double)f2, (double)(f3 - f4), 0.0, 0.0, 0.0, new int[0]);
                w.func_175688_a(EnumParticleTypes.FLAME, (double)(f + f5), (double)f2, (double)(f3 - f4), 0.0, 0.0, 0.0, new int[0]);
            }
            if (WorldUtil.getFacing(state) == EnumFacing.SOUTH) {
                w.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(f + f5), (double)f2, (double)(f3 + f4), 0.0, 0.0, 0.0, new int[0]);
                w.func_175688_a(EnumParticleTypes.FLAME, (double)(f + f5), (double)f2, (double)(f3 + f4), 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }
}
