// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item;

import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.item.Item;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraftforge.fluids.Fluid;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class MeatFeederItem extends IFCustomItem
{
    public MeatFeederItem() {
        super("meat_feeder");
        this.func_77625_d(1);
    }
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        final FluidHandlerItemStack handlerItemStack = new FluidHandlerItemStack(stack, 128000) {
            public boolean canFillFluidType(final FluidStack fluid) {
                return fluid.getFluid().equals(FluidsRegistry.MEAT);
            }
        };
        handlerItemStack.fill(new FluidStack((Fluid)FluidsRegistry.MEAT, 0), true);
        return (ICapabilityProvider)handlerItemStack;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        final FluidHandlerItemStack handlerItemStack = (FluidHandlerItemStack)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, EnumFacing.DOWN);
        tooltip.add(this.getFilledAmount(stack) + "/" + handlerItemStack.getTankProperties()[0].getCapacity() + "mb of Meat");
    }
    
    public int getFilledAmount(final ItemStack stack) {
        final FluidHandlerItemStack handlerItemStack = (FluidHandlerItemStack)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, EnumFacing.DOWN);
        return (handlerItemStack.getFluid() == null) ? 0 : handlerItemStack.getFluid().amount;
    }
    
    public void drain(final ItemStack stack, final int amount) {
        final FluidHandlerItemStack handlerItemStack = (FluidHandlerItemStack)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, EnumFacing.DOWN);
        handlerItemStack.drain(new FluidStack((Fluid)FluidsRegistry.MEAT, amount), true);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Item)this), "pip", "gig", " i ", 'p', ItemRegistry.plastic, 'i', "ingotIron", 'g', Items.field_151069_bo);
    }
}
