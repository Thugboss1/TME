// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.ghostbuster;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.lang.reflect.Field;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.world.World;
import pl.asie.foamfix.FoamFix;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.world.WorldEvent;

public class GhostBusterEventHandler
{
    @SubscribeEvent
    public void onWorldLoad(final WorldEvent.Load event) {
        if (event.getWorld() instanceof WorldServer) {
            FoamFix.logger.info("Overriding ChunkProviderServer in dimension " + event.getWorld().field_73011_w.getDimension() + "!");
            final ChunkProviderServerWrapped wrapped = new ChunkProviderServerWrapped((WorldServer)event.getWorld());
            try {
                final Field f = ReflectionHelper.findField((Class)World.class, "chunkProvider", "field_73020_y");
                f.setAccessible(true);
                f.set(event.getWorld(), wrapped);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
}
