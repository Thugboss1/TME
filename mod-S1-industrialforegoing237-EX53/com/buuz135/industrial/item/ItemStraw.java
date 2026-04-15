// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.EnumAction;
import com.buuz135.industrial.api.straw.StrawHandler;
import java.util.Optional;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import com.buuz135.industrial.utils.StrawUtils;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class ItemStraw extends IFCustomItem
{
    public ItemStraw() {
        super("straw");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ItemStack func_77654_b(@Nonnull final ItemStack heldStack, final World world, final EntityLivingBase entity) {
        if (!world.field_72995_K && entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            final RayTraceResult result = this.func_77621_a(world, player, true);
            if (result != null && result.field_72313_a == RayTraceResult.Type.BLOCK) {
                final BlockPos pos = result.func_178782_a();
                final IBlockState state = world.func_180495_p(pos);
                final Block block = state.func_177230_c();
                Fluid fluid = FluidRegistry.lookupFluidForBlock(block);
                FluidStack stack = null;
                if (fluid != null) {
                    stack = new FluidStack(fluid, 1000);
                    final IFluidHandler handler;
                    StrawUtils.getStrawHandler(stack).ifPresent(handler -> handler.onDrink(world, pos, stack, player, false));
                    world.func_175698_g(pos);
                    return heldStack;
                }
                if (block.hasTileEntity(state)) {
                    final TileEntity tile = world.func_175625_s(pos);
                    if (tile != null && tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null)) {
                        final IFluidHandler handler = (IFluidHandler)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
                        final IFluidTankProperties[] tankProperties;
                        final IFluidTankProperties[] fluidTankProperties = tankProperties = handler.getTankProperties();
                        for (final IFluidTankProperties properties : tankProperties) {
                            final FluidStack stack2 = properties.getContents();
                            if (stack2 != null) {
                                fluid = stack2.getFluid();
                                if (fluid != null && stack2.amount >= 1000) {
                                    final FluidStack copiedStack = stack2.copy();
                                    copiedStack.amount = 1000;
                                    final FluidStack out = handler.drain(copiedStack, false);
                                    if (out != null && out.amount == 1000) {
                                        StrawUtils.getStrawHandler(stack2).ifPresent(strawHandler -> strawHandler.onDrink(world, pos, stack, player, true));
                                        handler.drain(copiedStack, true);
                                        return heldStack;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return super.func_77654_b(heldStack, world, entity);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, @Nonnull final EnumHand handIn) {
        final RayTraceResult result = this.func_77621_a(worldIn, playerIn, true);
        if (result != null && result.field_72313_a == RayTraceResult.Type.BLOCK) {
            final BlockPos pos = result.func_178782_a();
            final IBlockState state = worldIn.func_180495_p(pos);
            final Block block = state.func_177230_c();
            Fluid fluid = FluidRegistry.lookupFluidForBlock(block);
            if (fluid != null) {
                final Optional<StrawHandler> handler = StrawUtils.getStrawHandler(new FluidStack(fluid, 1000));
                if (handler.isPresent()) {
                    playerIn.func_184598_c(handIn);
                }
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)playerIn.func_184586_b(handIn));
            }
            if (block.hasTileEntity(state)) {
                final TileEntity tile = worldIn.func_175625_s(pos);
                if (tile != null && tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null)) {
                    final IFluidHandler handler2 = (IFluidHandler)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
                    final IFluidTankProperties[] tankProperties;
                    final IFluidTankProperties[] fluidTankProperties = tankProperties = handler2.getTankProperties();
                    for (final IFluidTankProperties properties : tankProperties) {
                        final FluidStack stack = properties.getContents();
                        if (stack != null) {
                            fluid = stack.getFluid();
                            final Optional<StrawHandler> strawHandler = StrawUtils.getStrawHandler(stack);
                            if (fluid != null && strawHandler.isPresent() && stack.amount >= 1000) {
                                final FluidStack out = handler2.drain(stack, false);
                                if (out != null && out.amount >= 1000) {
                                    playerIn.func_184598_c(handIn);
                                    return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)playerIn.func_184586_b(handIn));
                                }
                            }
                        }
                    }
                }
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 30;
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.DRINK;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        tooltip.add("\"The One Who Codes\"");
    }
}
