// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.fluid;

import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class FluidCore extends Fluid
{
    public FluidCore(final String fluidName) {
        super(fluidName, new ResourceLocation("bloodarsenal", "blocks/" + fluidName + "_still"), new ResourceLocation("bloodarsenal", "blocks/" + fluidName + "_flowing"));
    }
    
    public String getLocalizedName(final FluidStack fluidStack) {
        return TextHelper.localize("tile.bloodarsenal.fluid." + this.fluidName + ".name", new Object[0]);
    }
}
