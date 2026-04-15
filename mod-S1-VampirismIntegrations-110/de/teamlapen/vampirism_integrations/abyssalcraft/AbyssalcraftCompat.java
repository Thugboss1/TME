// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.abyssalcraft;

import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import de.teamlapen.vampirism_integrations.IModCompat;

public class AbyssalcraftCompat implements IModCompat
{
    public static final String ID = "abyssalcraft";
    boolean disableSundamage_darklands;
    
    @Override
    public String getModID() {
        return "abyssalcraft";
    }
    
    @Override
    public void loadConfigs(final Configuration config, final ConfigCategory category) {
        this.disableSundamage_darklands = config.getBoolean("disabled_sundamage_darklands", category.getName(), true, "Whether to disable the sundamage in the darkland biomes or not");
    }
    
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
        if (step == IInitListener.Step.POST_INIT) {
            Biomes.registerNoSundamageBiomes(this);
        }
    }
}
