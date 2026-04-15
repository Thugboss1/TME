// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.fluids;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class QuicksandFluid extends Fluid
{
    public static final String name = "sand";
    public static final QuicksandFluid instance;
    
    public QuicksandFluid() {
        super("sand", new ResourceLocation("biomesoplenty:blocks/sand_still"), new ResourceLocation("biomesoplenty:blocks/sand_flowing"));
    }
    
    static {
        instance = new QuicksandFluid();
    }
}
