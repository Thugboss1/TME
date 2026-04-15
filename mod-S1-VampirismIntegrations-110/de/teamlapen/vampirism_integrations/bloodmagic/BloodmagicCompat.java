// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.bloodmagic;

import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import de.teamlapen.vampirism_integrations.IModCompat;

public class BloodmagicCompat implements IModCompat
{
    static float conversion_factor;
    
    @Override
    public String getModID() {
        return "bloodmagic";
    }
    
    @Override
    public void loadConfigs(final Configuration config, final ConfigCategory category) {
        BloodmagicCompat.conversion_factor = config.getFloat("life_essence_conversion_factor", category.getName(), 0.8f, 0.0f, 10.0f, "Blood Magic Life Essence * factor = Vampirism blood");
    }
    
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
        if (step == IInitListener.Step.POST_INIT) {
            BloodmagicBloodConversion.registerBloodConversion();
        }
    }
    
    static {
        BloodmagicCompat.conversion_factor = 0.8f;
    }
}
