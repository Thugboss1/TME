// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.fluids;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class PoisonFluid extends Fluid
{
    public static final String name = "poison";
    public static final PoisonFluid instance;
    
    public PoisonFluid() {
        super("poison", new ResourceLocation("biomesoplenty:blocks/poison_still"), new ResourceLocation("biomesoplenty:blocks/poison_flowing"));
    }
    
    static {
        instance = new PoisonFluid();
    }
}
