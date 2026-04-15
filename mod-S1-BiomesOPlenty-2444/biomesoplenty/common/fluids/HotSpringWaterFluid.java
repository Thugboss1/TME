// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.fluids;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class HotSpringWaterFluid extends Fluid
{
    public static final String name = "hot_spring_water";
    public static final HotSpringWaterFluid instance;
    
    public HotSpringWaterFluid() {
        super("hot_spring_water", new ResourceLocation("biomesoplenty:blocks/hot_spring_water_still"), new ResourceLocation("biomesoplenty:blocks/hot_spring_water_flowing"));
    }
    
    static {
        instance = new HotSpringWaterFluid();
    }
}
