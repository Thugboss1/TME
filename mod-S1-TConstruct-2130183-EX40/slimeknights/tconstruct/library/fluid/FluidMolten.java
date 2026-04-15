// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.fluid;

import slimeknights.tconstruct.library.Util;
import net.minecraft.item.EnumRarity;
import net.minecraft.util.ResourceLocation;

public class FluidMolten extends FluidColored
{
    public static ResourceLocation ICON_MetalStill;
    public static ResourceLocation ICON_MetalFlowing;
    
    public FluidMolten(final String fluidName, final int color) {
        this(fluidName, color, FluidMolten.ICON_MetalStill, FluidMolten.ICON_MetalFlowing);
    }
    
    public FluidMolten(final String fluidName, final int color, final ResourceLocation still, final ResourceLocation flow) {
        super(fluidName, color, still, flow);
        this.setDensity(2000);
        this.setViscosity(10000);
        this.setTemperature(1000);
        this.setLuminosity(10);
        this.setRarity(EnumRarity.UNCOMMON);
    }
    
    static {
        FluidMolten.ICON_MetalStill = Util.getResource("blocks/fluids/molten_metal");
        FluidMolten.ICON_MetalFlowing = Util.getResource("blocks/fluids/molten_metal_flow");
    }
}
