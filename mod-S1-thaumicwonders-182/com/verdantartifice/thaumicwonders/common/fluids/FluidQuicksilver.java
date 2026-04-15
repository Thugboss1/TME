// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.fluids;

import java.awt.Color;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class FluidQuicksilver extends Fluid
{
    public static final FluidQuicksilver INSTANCE;
    
    private FluidQuicksilver() {
        super("fluid_quicksilver", new ResourceLocation("thaumicwonders", "blocks/fluid_quicksilver"), new ResourceLocation("thaumicwonders", "blocks/fluid_quicksilver"));
        this.setViscosity(1560);
        this.setDensity(13593);
    }
    
    public int getColor() {
        return new Color(197, 197, 243).getRGB();
    }
    
    static {
        INSTANCE = new FluidQuicksilver();
    }
}
