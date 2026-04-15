// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat;

import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import de.teamlapen.lib.lib.util.IModCompat;

public class SpongeModCompat implements IModCompat
{
    public static final String MODID = "sponge";
    
    @Override
    public String getModID() {
        return "sponge";
    }
    
    @Override
    public void loadConfigs(final Configuration config, final ConfigCategory category) {
    }
    
    @Override
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
    }
}
