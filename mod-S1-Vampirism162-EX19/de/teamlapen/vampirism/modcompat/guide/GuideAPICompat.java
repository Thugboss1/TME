// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.guide;

import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import de.teamlapen.lib.lib.util.IModCompat;

public class GuideAPICompat implements IModCompat
{
    @Override
    public String getModID() {
        return "guideapi";
    }
    
    @Override
    public void loadConfigs(final Configuration config, final ConfigCategory category) {
    }
    
    @Override
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
    }
}
