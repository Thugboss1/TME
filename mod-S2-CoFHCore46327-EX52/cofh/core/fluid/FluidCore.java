// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.fluid;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class FluidCore extends Fluid
{
    public FluidCore(final String fluidName, final String modName) {
        super(fluidName, new ResourceLocation(modName, "blocks/fluid/" + fluidName + "_still"), new ResourceLocation(modName, "blocks/fluid/" + fluidName + "_flow"));
    }
}
