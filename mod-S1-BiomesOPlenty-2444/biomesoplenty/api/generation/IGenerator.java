// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.generation;

import biomesoplenty.api.config.IConfigObj;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;

public interface IGenerator
{
    void scatter(final World p0, final Random p1, final BlockPos p2);
    
    boolean generate(final World p0, final Random p1, final BlockPos p2);
    
    void setStage(final GeneratorStage p0);
    
    void setName(final String p0);
    
    String getName();
    
    String getIdentifier();
    
    GeneratorStage getStage();
    
    void configure(final IConfigObj p0);
    
    public interface IGeneratorBuilder<T extends IGenerator>
    {
        T create();
    }
}
