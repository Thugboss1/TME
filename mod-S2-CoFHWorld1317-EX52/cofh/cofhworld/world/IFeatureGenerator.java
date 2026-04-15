// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world;

import net.minecraft.world.World;
import java.util.Random;

public interface IFeatureGenerator
{
    String getFeatureName();
    
    boolean generateFeature(final Random p0, final int p1, final int p2, final World p3, final boolean p4, final boolean p5);
}
