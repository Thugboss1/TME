// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.world;

import java.util.List;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.world.IBiomeType")
public interface IBiomeType
{
    Object getInternal();
    
    @ZenGetter("name")
    String getName();
    
    @ZenGetter("biomes")
    List<IBiome> getBiomes();
}
