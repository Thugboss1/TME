// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.event;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraftforge.event.entity.living.LivingEvent;
import java.util.Iterator;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import com.buuz135.industrial.item.MeatFeederItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class MeatFeederTickHandler
{
    public static boolean meatTick(final ItemStack feeder, final EntityPlayer player) {
        final int filledAmount = ((MeatFeederItem)feeder.func_77973_b()).getFilledAmount(feeder);
        if (filledAmount >= 400 && (player.func_71024_bL().func_75115_e() < 20.0f || player.func_71024_bL().func_75116_a() < 20)) {
            ((MeatFeederItem)feeder.func_77973_b()).drain(feeder, 400);
            player.func_71024_bL().func_75122_a(1, 1.0f);
            return true;
        }
        for (final ItemStack stack : player.field_71071_by.field_70462_a) {
            if (stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                final IFluidHandlerItem itemCap = (IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                if (!feeder.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                    continue;
                }
                final FluidStack amount = ((IFluidHandlerItem)feeder.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)).drain(128000, false);
                final FluidStack fluidStack = itemCap.drain(new FluidStack((Fluid)FluidsRegistry.MEAT, (amount == null) ? 128000 : (128000 - amount.amount)), false);
                if (fluidStack == null) {
                    continue;
                }
                final int filled = ((IFluidHandlerItem)feeder.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)).fill(fluidStack, true);
                if (filled > 0) {
                    itemCap.drain(filled, true);
                    break;
                }
                continue;
            }
        }
        return false;
    }
    
    @SubscribeEvent
    public void onTick(final LivingEvent.LivingUpdateEvent event) {
        if (!event.getEntityLiving().func_130014_f_().field_72995_K && event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            if (player.func_71024_bL().func_75121_c() || player.func_71024_bL().func_75115_e() < 10.0f) {
                for (final ItemStack stack : player.field_71071_by.field_70462_a) {
                    if (stack.func_77973_b().equals(ItemRegistry.meatFeederItem)) {
                        meatTick(stack, (EntityPlayer)event.getEntityLiving());
                    }
                }
            }
        }
    }
}
