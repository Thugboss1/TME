// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.evilcraft;

import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import de.teamlapen.vampirism_integrations.IModCompat;

public class EvilCraftCompat implements IModCompat
{
    static float conversionFactor;
    
    @Override
    public String getModID() {
        return "evilcraft";
    }
    
    @Override
    public void loadConfigs(final Configuration config, final ConfigCategory category) {
        EvilCraftCompat.conversionFactor = config.getFloat("blood_conversion_factor", category.getName(), 0.8f, 0.0f, 20.0f, "Evilcraft Blood * factor = Vampirism Blood");
    }
    
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
        if (step == IInitListener.Step.POST_INIT) {
            EvilCraftBloodConversion.registerBloodConversion();
        }
    }
    
    static {
        EvilCraftCompat.conversionFactor = 0.8f;
    }
}
