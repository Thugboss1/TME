// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.fluids;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class BloodFluid extends Fluid
{
    public static final String name = "blood";
    public static final BloodFluid instance;
    
    public BloodFluid() {
        super("blood", new ResourceLocation("biomesoplenty:blocks/blood_still"), new ResourceLocation("biomesoplenty:blocks/blood_flowing"));
    }
    
    static {
        instance = new BloodFluid();
    }
}
