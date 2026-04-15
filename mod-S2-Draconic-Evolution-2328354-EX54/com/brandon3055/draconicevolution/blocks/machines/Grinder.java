// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.machines;

import net.minecraft.block.BlockHorizontal;
import net.minecraftforge.fml.common.network.internal.FMLNetworkHandler;
import com.brandon3055.draconicevolution.DraconicEvolution;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import com.brandon3055.draconicevolution.blocks.tileentity.TileGrinder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockMobSafe;

public class Grinder extends BlockMobSafe implements ITileEntityProvider
{
    public static final PropertyDirection FACING;
    public static final PropertyBool ACTIVE;
    
    public Grinder() {
        super(Material.field_151573_f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)Grinder.FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)Grinder.ACTIVE, (Comparable)false));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)Grinder.FACING, (IProperty)Grinder.ACTIVE });
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileGrinder tileGrinder = (worldIn.func_175625_s(pos) instanceof TileGrinder) ? worldIn.func_175625_s(pos) : null;
        return state.func_177226_a((IProperty)Grinder.ACTIVE, (Comparable)(tileGrinder != null && tileGrinder.active.value));
    }
    
    public IBlockState func_176203_a(final int meta) {
        EnumFacing enumfacing = EnumFacing.func_82600_a(meta);
        if (enumfacing.func_176740_k() == EnumFacing.Axis.Y) {
            enumfacing = EnumFacing.NORTH;
        }
        return this.func_176223_P().func_177226_a((IProperty)Grinder.FACING, (Comparable)enumfacing);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return super.func_185496_a(state, source, pos);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)Grinder.FACING)).func_176745_a();
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)Grinder.FACING, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)Grinder.FACING)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirrorIn) {
        return state.func_185907_a(mirrorIn.func_185800_a((EnumFacing)state.func_177229_b((IProperty)Grinder.FACING)));
    }
    
    public boolean rotateBlock(final World world, final BlockPos pos, final EnumFacing axis) {
        final boolean b = super.rotateBlock(world, pos, axis);
        final TileEntity tile = world.func_175625_s(pos);
        if (b && tile instanceof TileGrinder) {
            ((TileGrinder)tile).updateKillBox();
        }
        return b;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)Grinder.FACING, (Comparable)placer.func_174811_aO().func_176734_d());
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        worldIn.func_180501_a(pos, state.func_177226_a((IProperty)Grinder.FACING, (Comparable)placer.func_174811_aO()), 2);
        super.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileGrinder();
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileGrinder && world.field_72995_K) {
                final AxisAlignedBB bb = ((TileGrinder)tile).getKillBoxForRender();
                for (double i = 0.0; i <= 7.0; i += 0.01) {
                    final Vec3D minX = new Vec3D(bb.field_72340_a + i, bb.field_72338_b, bb.field_72339_c);
                    final Vec3D minY = new Vec3D(bb.field_72340_a, bb.field_72338_b + i, bb.field_72339_c);
                    final Vec3D minZ = new Vec3D(bb.field_72340_a, bb.field_72338_b, bb.field_72339_c + i);
                    BCEffectHandler.spawnFX(DEParticles.LINE_INDICATOR, world, minX, new Vec3D(), new int[] { 0, 255, 255, 130 });
                    BCEffectHandler.spawnFX(DEParticles.LINE_INDICATOR, world, minY, new Vec3D(), new int[] { 0, 255, 255, 130 });
                    BCEffectHandler.spawnFX(DEParticles.LINE_INDICATOR, world, minZ, new Vec3D(), new int[] { 0, 255, 255, 130 });
                    final Vec3D maxX = new Vec3D(bb.field_72336_d - i, bb.field_72337_e, bb.field_72334_f);
                    final Vec3D maxY = new Vec3D(bb.field_72336_d, bb.field_72337_e - i, bb.field_72334_f);
                    final Vec3D maxZ = new Vec3D(bb.field_72336_d, bb.field_72337_e, bb.field_72334_f - i);
                    BCEffectHandler.spawnFX(DEParticles.LINE_INDICATOR, world, maxX, new Vec3D(), new int[] { 0, 255, 255, 130 });
                    BCEffectHandler.spawnFX(DEParticles.LINE_INDICATOR, world, maxY, new Vec3D(), new int[] { 0, 255, 255, 130 });
                    BCEffectHandler.spawnFX(DEParticles.LINE_INDICATOR, world, maxZ, new Vec3D(), new int[] { 0, 255, 255, 130 });
                }
            }
        }
        else if (!world.field_72995_K) {
            FMLNetworkHandler.openGui(player, (Object)DraconicEvolution.instance, 2, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileGrinder) {
            ((TileGrinder)tileEntity).updateKillBox();
            ((TileGrinder)tileEntity).powered = world.func_175640_z(pos);
        }
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos neighbor) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileGrinder) {
            ((TileGrinder)tileEntity).updateKillBox();
        }
    }
    
    static {
        FACING = BlockHorizontal.field_185512_D;
        ACTIVE = PropertyBool.func_177716_a("active");
    }
}
