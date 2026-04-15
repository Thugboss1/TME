// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.fluid;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class ManaFluid extends Fluid
{
    public ManaFluid(final String fluidName) {
        super(fluidName, new ResourceLocation("extrabotany", "blocks/fluid/" + fluidName + "_still"), new ResourceLocation("extrabotany", "blocks/fluid/" + fluidName + "_flow"));
        this.setViscosity(1200);
        this.setTemperature(100);
        this.setLuminosity(12);
    }
}
