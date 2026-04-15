// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.fluids;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class FluidCrystalWater extends Fluid
{
    public FluidCrystalWater() {
        super("crystal_water", new ResourceLocation("thaumadditions", "blocks/crystal_water_still"), new ResourceLocation("thaumadditions", "blocks/crystal_water_flow"));
        this.setUnlocalizedName("thaumadditions:crystal_water");
    }
    
    public int getColor() {
        return -12740199;
    }
    
    public String getUnlocalizedName() {
        return "fluid.thaumadditions:crystal_water";
    }
}
