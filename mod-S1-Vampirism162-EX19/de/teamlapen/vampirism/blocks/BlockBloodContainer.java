// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import de.teamlapen.lib.lib.block.PropertyStringUnlisted;
import net.minecraftforge.common.property.Properties;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import de.teamlapen.lib.lib.util.FluidLib;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.vampirism.core.ModFluids;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.ChunkCache;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import de.teamlapen.vampirism.tileentity.TileBloodContainer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraftforge.common.property.IUnlistedProperty;

public class BlockBloodContainer extends VampirismBlockContainer
{
    public static final IUnlistedProperty<Integer> FLUID_LEVEL;
    public static final IUnlistedProperty<String> FLUID_NAME;
    public static final String regName = "blood_container";
    
    public BlockBloodContainer() {
        super("blood_container", Material.field_151592_s);
        this.func_149711_c(1.0f);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileBloodContainer();
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final IExtendedBlockState extendedState = (IExtendedBlockState)state;
        final TileBloodContainer tile = (TileBloodContainer)((world instanceof ChunkCache) ? ((ChunkCache)world).func_190300_a(pos, Chunk.EnumCreateEntityType.CHECK) : world.func_175625_s(pos));
        if (tile != null) {
            final FluidStack fluid = tile.getTankInfo().fluid;
            final float amount = (fluid == null) ? 0.0f : (fluid.amount / 900.0f);
            return (IBlockState)extendedState.withProperty((IUnlistedProperty)BlockBloodContainer.FLUID_LEVEL, (Object)((amount > 0.0f && amount < 1.0f) ? 1 : ((int)amount))).withProperty((IUnlistedProperty)BlockBloodContainer.FLUID_NAME, (Object)((fluid == null) ? "" : fluid.getFluid().getName()));
        }
        return (IBlockState)extendedState.withProperty((IUnlistedProperty)BlockBloodContainer.FLUID_LEVEL, (Object)0).withProperty((IUnlistedProperty)BlockBloodContainer.FLUID_NAME, (Object)"");
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public void func_149666_a(final CreativeTabs itemIn, final NonNullList<ItemStack> items) {
        super.func_149666_a(itemIn, (NonNullList)items);
        final ItemStack stack = new ItemStack((Block)this, 1);
        final FluidStack fluid = new FluidStack(ModFluids.blood, 12600);
        stack.func_77983_a("fluid", (NBTBase)fluid.writeToNBT(new NBTTagCompound()));
        items.add((Object)stack);
    }
    
    public void func_180657_a(final World worldIn, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack heldStack) {
        final ItemStack stack = new ItemStack((Block)ModBlocks.blood_container, 1);
        if (te != null) {
            final FluidStack fluid = ((TileBloodContainer)te).getTankInfo().fluid;
            if (fluid != null && fluid.amount > 0) {
                stack.func_77983_a("fluid", (NBTBase)fluid.writeToNBT(new NBTTagCompound()));
            }
        }
        func_180635_a(worldIn, pos, stack);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            final ItemStack stack = playerIn.func_184586_b(hand);
            if (!stack.func_190926_b() && FluidLib.hasFluidItemCap(stack)) {
                final TileBloodContainer bloodContainer = (TileBloodContainer)worldIn.func_175625_s(pos);
                final IFluidHandler source = (IFluidHandler)bloodContainer.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
                if (playerIn.func_70093_af()) {
                    final FluidActionResult result = FluidUtil.tryFillContainer(stack, source, Integer.MAX_VALUE, playerIn, true);
                    if (result.isSuccess()) {
                        playerIn.func_184611_a(hand, result.getResult());
                    }
                }
                else {
                    final FluidActionResult result = FluidUtil.tryEmptyContainer(stack, source, Integer.MAX_VALUE, playerIn, true);
                    if (result.isSuccess()) {
                        playerIn.func_184611_a(hand, result.getResult());
                    }
                }
                return true;
            }
        }
        return true;
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(worldIn, pos, state, placer, stack);
        if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("fluid")) {
            final NBTTagCompound nbt = stack.func_77978_p().func_74775_l("fluid");
            final FluidStack fluid = FluidStack.loadFluidStackFromNBT(nbt);
            if (fluid == null) {
                VampirismMod.log.w("BloodContainer", "Failed to load fluid from item nbt %s", nbt);
            }
            else {
                final TileEntity tile = worldIn.func_175625_s(pos);
                if (tile instanceof TileBloodContainer) {
                    ((TileBloodContainer)tile).setFluidStack(fluid);
                }
            }
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[0], new IUnlistedProperty[] { BlockBloodContainer.FLUID_LEVEL, BlockBloodContainer.FLUID_NAME });
    }
    
    static {
        FLUID_LEVEL = (IUnlistedProperty)new Properties.PropertyAdapter((IProperty)PropertyInteger.func_177719_a("fluidLevel", 0, 14));
        FLUID_NAME = (IUnlistedProperty)new PropertyStringUnlisted("fluidName");
    }
}
