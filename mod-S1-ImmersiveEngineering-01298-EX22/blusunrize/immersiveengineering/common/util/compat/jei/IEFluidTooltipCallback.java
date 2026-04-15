// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei;

import java.util.Collection;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;
import blusunrize.immersiveengineering.common.util.IEFluid;
import java.util.List;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.gui.ITooltipCallback;

public class IEFluidTooltipCallback implements ITooltipCallback<FluidStack>
{
    public void onTooltip(final int slotIndex, final boolean input, final FluidStack ingredient, final List<String> tooltip) {
        if (ingredient != null && ingredient.getFluid() instanceof IEFluid) {
            final ArrayList<String> fluidInfo = new ArrayList<String>();
            ((IEFluid)ingredient.getFluid()).addTooltipInfo(ingredient, null, fluidInfo);
            if (tooltip.size() > 1) {
                tooltip.addAll(1, fluidInfo);
            }
            else {
                tooltip.addAll(fluidInfo);
            }
        }
    }
}
