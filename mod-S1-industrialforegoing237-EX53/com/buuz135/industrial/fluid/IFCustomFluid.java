// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.fluid;

import net.minecraftforge.fluids.FluidRegistry;
import java.awt.Color;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class IFCustomFluid extends Fluid
{
    public IFCustomFluid(final String fluidName, final int temperature) {
        super(fluidName, new ResourceLocation("industrialforegoing", "blocks/fluids/base_still"), new ResourceLocation("industrialforegoing", "blocks/fluids/base_flow"));
        this.setDensity(3000).setViscosity(6000).setTemperature(temperature);
    }
    
    public IFCustomFluid(final String fluidName, final int temperature, final ResourceLocation still, final ResourceLocation flow) {
        super(fluidName, still, flow);
        this.setDensity(3000).setViscosity(6000).setTemperature(temperature);
    }
    
    public IFCustomFluid(final String fluidName, final int temperature, final Color color) {
        this(fluidName, temperature);
        this.setColor(color);
    }
    
    public void register() {
        FluidRegistry.registerFluid((Fluid)this);
        FluidRegistry.addBucketForFluid((Fluid)this);
    }
}
