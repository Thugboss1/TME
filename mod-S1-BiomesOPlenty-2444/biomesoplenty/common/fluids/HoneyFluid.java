// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.fluids;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class HoneyFluid extends Fluid
{
    public static final String name = "honey";
    public static final HoneyFluid instance;
    
    public HoneyFluid() {
        super("honey", new ResourceLocation("biomesoplenty:blocks/honey_still"), new ResourceLocation("biomesoplenty:blocks/honey_flowing"));
    }
    
    static {
        instance = new HoneyFluid();
    }
}
