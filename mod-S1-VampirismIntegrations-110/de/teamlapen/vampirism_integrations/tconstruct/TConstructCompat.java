// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.tconstruct;

import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import de.teamlapen.vampirism_integrations.IModCompat;

public class TConstructCompat implements IModCompat
{
    static float conversion_factor;
    
    @Override
    public String getModID() {
        return "tconstruct";
    }
    
    @Override
    public void loadConfigs(final Configuration config, final ConfigCategory category) {
        TConstructCompat.conversion_factor = config.getFloat("blood_conversion_factor", category.getName(), 0.8f, 0.0f, 10.0f, "Tinker blood * factor = Vampirism Blood");
    }
    
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
        if (step == IInitListener.Step.POST_INIT) {
            TConstructBloodConversion.registerBloodConversion();
        }
    }
    
    static {
        TConstructCompat.conversion_factor = 0.8f;
    }
}
