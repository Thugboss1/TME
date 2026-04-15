// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.toroquest;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import de.teamlapen.vampirism_integrations.IModCompat;

public class ToroQuestCompat implements IModCompat
{
    @Override
    public String getModID() {
        return "toroquest";
    }
    
    @Override
    public void loadConfigs(final Configuration config, final ConfigCategory category) {
    }
    
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
        if (step == IInitListener.Step.INIT) {
            MinecraftForge.EVENT_BUS.register((Object)new ToroQuestAIHandler());
        }
    }
}
