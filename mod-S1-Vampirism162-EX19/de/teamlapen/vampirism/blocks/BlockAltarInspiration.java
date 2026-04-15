// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraftforge.common.property.Properties;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import de.teamlapen.lib.lib.util.FluidLib;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.BlockRenderLayer;
import de.teamlapen.vampirism.tileentity.TileAltarInspiration;
import net.minecraft.tileentity.TileEntity;
import de.teamlapen.vampirism.world.VampirismWorldData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraftforge.common.property.IUnlistedProperty;

public class BlockAltarInspiration extends VampirismBlockContainer
{
    public static final String regName = "altar_inspiration";
    public static final IUnlistedProperty<Integer> FLUID_LEVEL;
    
    public BlockAltarInspiration() {
        super("altar_inspiration", Material.field_151573_f);
        this.setHarvestLevel("pickaxe", 1);
        this.func_149711_c(2.0f);
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_180663_b(worldIn, pos, state);
        VampirismWorldData.get(worldIn).onAltarInspirationDestroyed(pos);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileAltarInspiration();
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final IExtendedBlockState extendedBlockState = (IExtendedBlockState)state;
        final TileAltarInspiration tile = (TileAltarInspiration)world.func_175625_s(pos);
        if (tile != null) {
            final FluidStack fluid = tile.getTankInfo().fluid;
            if (fluid != null) {
                final float i = fluid.amount / 10000.0f * 10.0f;
                final int l = (i > 0.0f && i < 1.0f) ? 1 : ((int)i);
                return (IBlockState)extendedBlockState.withProperty((IUnlistedProperty)BlockAltarInspiration.FLUID_LEVEL, (Object)l);
            }
        }
        return (IBlockState)extendedBlockState.withProperty((IUnlistedProperty)BlockAltarInspiration.FLUID_LEVEL, (Object)0);
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = playerIn.func_184586_b(hand);
        if (!stack.func_190926_b() && !worldIn.field_72995_K && FluidLib.hasFluidItemCap(stack)) {
            final TileAltarInspiration tileEntity = (TileAltarInspiration)worldIn.func_175625_s(pos);
            if (!playerIn.func_70093_af()) {
                final FluidActionResult result = FluidUtil.tryEmptyContainer(stack, (IFluidHandler)tileEntity.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null), Integer.MAX_VALUE, playerIn, true);
                if (result.isSuccess()) {
                    playerIn.func_184611_a(hand, result.getResult());
                }
            }
            worldIn.func_184138_a(pos, state, state, 3);
            tileEntity.func_70296_d();
            return true;
        }
        if (stack.func_190926_b()) {
            final TileAltarInspiration tileEntity = (TileAltarInspiration)worldIn.func_175625_s(pos);
            tileEntity.startRitual(playerIn);
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return super.func_176225_a(blockState, blockAccess, pos, side);
    }
    
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[0], new IUnlistedProperty[] { BlockAltarInspiration.FLUID_LEVEL });
    }
    
    static {
        FLUID_LEVEL = (IUnlistedProperty)new Properties.PropertyAdapter((IProperty)PropertyInteger.func_177719_a("fluidLevel", 0, 10));
    }
}
