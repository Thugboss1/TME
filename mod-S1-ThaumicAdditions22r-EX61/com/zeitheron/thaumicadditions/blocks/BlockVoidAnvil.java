// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import net.minecraft.util.Rotation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.entity.EntityLivingBase;
import com.zeitheron.hammercore.internal.GuiManager;
import com.zeitheron.thaumicadditions.init.GuisTAR;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.properties.IProperty;
import com.zeitheron.hammercore.internal.blocks.base.IBlockHorizontal;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.BlockFalling;

public class BlockVoidAnvil extends BlockFalling
{
    protected static final AxisAlignedBB X_AXIS_AABB;
    protected static final AxisAlignedBB Z_AXIS_AABB;
    
    public BlockVoidAnvil() {
        super(Material.field_151573_f);
        this.func_149672_a(SoundType.field_185858_k);
        this.func_149663_c("void_anvil");
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return (((EnumFacing)state.func_177229_b((IProperty)IBlockHorizontal.FACING)).func_176740_k() == EnumFacing.Axis.X) ? BlockVoidAnvil.X_AXIS_AABB : BlockVoidAnvil.Z_AXIS_AABB;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        GuiManager.openGuiCallback(GuisTAR.VOID_ANVIL, playerIn, worldIn, pos);
        return true;
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        final EnumFacing enumfacing = placer.func_174811_aO().func_176746_e();
        return super.func_180642_a(worldIn, pos, facing, hitX, hitY, hitZ, meta, placer).func_177226_a((IProperty)IBlockHorizontal.FACING, (Comparable)enumfacing);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IBlockHorizontal.FACING });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)IBlockHorizontal.FACING)).func_176736_b();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)IBlockHorizontal.FACING, (Comparable)EnumFacing.field_176754_o[meta % 4]);
    }
    
    protected void func_149829_a(final EntityFallingBlock fallingEntity) {
        fallingEntity.func_145806_a(true);
    }
    
    public void func_176502_a_(final World worldIn, final BlockPos pos, final IBlockState fallingState, final IBlockState hitState) {
        worldIn.func_175718_b(1031, pos, 0);
    }
    
    public void func_190974_b(final World worldIn, final BlockPos pos) {
        worldIn.func_175718_b(1029, pos, 0);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return (state.func_177230_c() != this) ? state : state.func_177226_a((IProperty)IBlockHorizontal.FACING, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)IBlockHorizontal.FACING)));
    }
    
    static {
        X_AXIS_AABB = new AxisAlignedBB(0.0, 0.0, 0.125, 1.0, 1.0, 0.875);
        Z_AXIS_AABB = new AxisAlignedBB(0.125, 0.0, 0.0, 0.875, 1.0, 1.0);
    }
}
