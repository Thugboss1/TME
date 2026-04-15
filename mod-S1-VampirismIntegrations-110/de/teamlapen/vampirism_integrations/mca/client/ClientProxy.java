// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.mca.client;

import mca.client.render.RenderVillagerMCA;
import de.teamlapen.vampirism_integrations.mca.EntityAngryVillagerMCA;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import de.teamlapen.vampirism_integrations.mca.EntityConvertedVillagerMCA;

public class ClientProxy
{
    public static void registerRenderer() {
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityConvertedVillagerMCA.class, RenderVillagerMCAConverted::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityAngryVillagerMCA.class, RenderVillagerMCA::new);
    }
}
