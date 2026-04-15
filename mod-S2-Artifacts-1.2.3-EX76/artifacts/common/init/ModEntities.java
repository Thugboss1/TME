// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.init;

import artifacts.common.entity.EntityHallowStar;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import artifacts.Artifacts;
import artifacts.common.entity.EntityMimic;
import net.minecraft.util.ResourceLocation;

public class ModEntities
{
    public static void init() {
        EntityRegistry.registerModEntity(new ResourceLocation("artifacts", "mimic"), (Class)EntityMimic.class, "artifacts.mimic", 0, (Object)Artifacts.instance, 64, 3, true, 11695909, 2496257);
        EntityRegistry.registerModEntity(new ResourceLocation("artifacts", "hallow_star"), (Class)EntityHallowStar.class, "artifacts.hallow_star", 1, (Object)Artifacts.instance, 64, 3, true);
    }
}
