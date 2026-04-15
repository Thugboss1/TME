// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.waila;

import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.block.ITileEntityProvider;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

class TankDataProvider implements IWailaDataProvider
{
    @Nonnull
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (accessor.getBlock() instanceof ITileEntityProvider && accessor.getTileEntity().hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, accessor.getSide())) {
            final IFluidHandler fluidHandler = (IFluidHandler)accessor.getTileEntity().getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, accessor.getSide());
            for (final IFluidTankProperties info : fluidHandler.getTankProperties()) {
                final FluidStack c = info.getContents();
                if (c != null) {
                    currenttip.add(String.format("%s%s: %d/%d", TextFormatting.RED, c.getLocalizedName(), c.amount / 100, info.getCapacity() / 100));
                }
            }
        }
        return currenttip;
    }
}
